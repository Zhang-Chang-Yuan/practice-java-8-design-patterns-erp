package erp.singleton.p2;

import java.util.*;
import java.time.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * 全局唯一的流水号生成器
 */
public final class SequenceGenerator {
    private static volatile SequenceGenerator instance;
    private final Map<String, AtomicInteger> counters = new ConcurrentHashMap<String, AtomicInteger>();
    private final SequenceStore store;

    private SequenceGenerator() {
        // TODO: 初始化 store（默认 data/sequence.properties）并从磁盘恢复计数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    SequenceGenerator(SequenceStore store) {
        // TODO: 包级构造器，供测试注入内存版 store
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public static SequenceGenerator getInstance() {
        // TODO: 单例获取
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String nextNo(String prefix) {
        // TODO: 按 prefix + 当天日期取号并格式化；取号后刷盘
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String nextNo(String prefix, LocalDate date) {
        // TODO: 指定日期取号（测试跨天用）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int peek(String prefix) {
        // TODO: 查看下一个号，不消耗
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void reloadFromDisk() {
        // TODO: 清空内存计数并从磁盘重新加载，模拟重启
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
