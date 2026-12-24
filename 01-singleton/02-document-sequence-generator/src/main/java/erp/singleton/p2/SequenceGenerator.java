package erp.singleton.p2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 全局唯一的流水号生成器。
 *
 * <p>按“前缀 + 日期”分段自增；单例使用双重检查锁定。号段值持久化到
 * sequence.properties，原子文件替换避免并发写盘出现半截文件。</p>
 */
public final class SequenceGenerator {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.BASIC_ISO_DATE;
    private static final int SAVE_BATCH = 100;

    private static volatile SequenceGenerator instance;

    private final SequenceStore store;
    private final Map<String, AtomicInteger> counters = new ConcurrentHashMap<String, AtomicInteger>();
    private final Object lock = new Object();
    private int pendingSaves;

    private SequenceGenerator() {
        this(new SequenceStore());
    }

    /** 包级构造器用于测试时注入 SequenceStore。 */
    SequenceGenerator(SequenceStore store) {
        this.store = Objects.requireNonNull(store, "store 不能为空");
        reloadFromDisk();
    }

    public static SequenceGenerator getInstance() {
        SequenceGenerator local = instance;
        if (local == null) {
            synchronized (SequenceGenerator.class) {
                local = instance;
                if (local == null) {
                    local = new SequenceGenerator();
                    instance = local;
                    System.out.println("[SequenceGenerator] 初始化完成，已从磁盘恢复 "
                            + local.counters.size() + " 个号段");
                }
            }
        }
        return local;
    }

    public String nextNo(String prefix) {
        return nextNo(prefix, LocalDate.now());
    }

    /**
     * 指定日期取号。日期作为参数传入，避免测试跨天时依赖系统时钟。
     */
    public String nextNo(String prefix, LocalDate date) {
        String normalizedPrefix = normalizePrefix(prefix);
        LocalDate safeDate = requireDate(date);
        String datePart = safeDate.format(DATE_FORMAT);
        String key = normalizedPrefix + datePart;

        int sequence;
        synchronized (lock) {
            AtomicInteger counter = counters.get(key);
            if (counter == null) {
                counter = new AtomicInteger(0);
                counters.put(key, counter);
            }
            sequence = counter.incrementAndGet();
            pendingSaves++;
            if (pendingSaves >= SAVE_BATCH) {
                store.save(snapshotLocked());
                pendingSaves = 0;
            }
        }
        return normalizedPrefix + datePart + "-" + padSequence(sequence);
    }

    /**
     * 查看当前日期指定前缀的下一个序号，不消耗序号。
     */
    public int peek(String prefix) {
        return peek(prefix, LocalDate.now());
    }

    public int peek(String prefix, LocalDate date) {
        String normalizedPrefix = normalizePrefix(prefix);
        LocalDate safeDate = requireDate(date);
        String key = normalizedPrefix + safeDate.format(DATE_FORMAT);
        synchronized (lock) {
            AtomicInteger counter = counters.get(key);
            return counter == null ? 1 : counter.get() + 1;
        }
    }

    /**
     * 查看指定日期的下一个完整流水号，不消耗序号。
     */
    public String peekNo(String prefix, LocalDate date) {
        String normalizedPrefix = normalizePrefix(prefix);
        LocalDate safeDate = requireDate(date);
        int next = peek(normalizedPrefix, safeDate);
        return normalizedPrefix + safeDate.format(DATE_FORMAT) + "-" + padSequence(next);
    }

    /**
     * 把内存中最新号段立即刷盘。批量刷盘可减少 IO；需要强持久化时显式调用。
     */
    public void flush() {
        synchronized (lock) {
            store.save(snapshotLocked());
            pendingSaves = 0;
        }
    }

    /**
     * 模拟进程重启：丢弃内存号段并从磁盘重新加载。
     */
    public void reloadFromDisk() {
        synchronized (lock) {
            Map<String, Integer> loaded = store.load();
            counters.clear();
            for (Map.Entry<String, Integer> entry : loaded.entrySet()) {
                counters.put(entry.getKey(), new AtomicInteger(entry.getValue().intValue()));
            }
            pendingSaves = 0;
        }
    }

    /** 测试用：重置某个号段并立即落盘。 */
    public void reset(String prefix, LocalDate date) {
        String normalizedPrefix = normalizePrefix(prefix);
        LocalDate safeDate = requireDate(date);
        String key = normalizedPrefix + safeDate.format(DATE_FORMAT);
        synchronized (lock) {
            counters.put(key, new AtomicInteger(0));
            store.save(snapshotLocked());
            pendingSaves = 0;
        }
    }

    private Map<String, Integer> snapshotLocked() {
        Map<String, Integer> snapshot = new HashMap<String, Integer>(counters.size());
        for (Map.Entry<String, AtomicInteger> entry : counters.entrySet()) {
            snapshot.put(entry.getKey(), Integer.valueOf(entry.getValue().get()));
        }
        return snapshot;
    }

    private static String padSequence(int sequence) {
        String text = Integer.toString(sequence);
        StringBuilder sb = new StringBuilder();
        for (int i = text.length(); i < 4; i++) {
            sb.append('0');
        }
        sb.append(text);
        return sb.toString();
    }

    private static String normalizePrefix(String prefix) {
        if (prefix == null || prefix.trim().isEmpty()) {
            throw new IllegalArgumentException("流水号前缀不能为空");
        }
        String normalized = prefix.trim();
        for (int i = 0; i < normalized.length(); i++) {
            char c = normalized.charAt(i);
            if (Character.isWhitespace(c) || c == '=' || c == '#' || c == '\r' || c == '\n') {
                throw new IllegalArgumentException("流水号前缀包含非法字符: [" + prefix + "]");
            }
        }
        return normalized;
    }

    private static LocalDate requireDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("日期不能为空");
        }
        return date;
    }
}
