package erp.singleton.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 字典缓存单例，使用静态内部类 Holder 实现。
 *
 * <p>Holder 类在首次调用 getInstance() 时才初始化，JVM 类初始化保证线程安全；
 * 不依赖显式同步，也没有反射重复构造的路径。resetForTest() 仅供单元测试，
 * 生产环境随意清空共享缓存会导致回源风暴和状态不一致。</p>
 */
public final class DictCache {
    private static final Path DICT_FILE = Paths.get("data/dict.csv");

    private final Object loadLock = new Object();
    private final AtomicInteger loadCount = new AtomicInteger();
    private volatile Map<String, Map<String, String>> cache = Collections.emptyMap();
    private volatile boolean loaded;

    private DictCache() {
        // 延迟到首次读取时加载，便于 resetForTest() 后验证重新加载。
    }

    private static final class Holder {
        private static final DictCache INSTANCE = new DictCache();
    }

    public static DictCache getInstance() {
        return Holder.INSTANCE;
    }

    /**
     * 查询字典；type 或 code 不存在返回 null（字典未命中是正常业务，不抛异常）。
     */
    public String get(String type, String code) {
        ensureLoaded();
        Map<String, String> byType = cache.get(type);
        return byType == null ? null : byType.get(code);
    }

    /**
     * 返回某类型下全部字典项的只读视图；类型不存在返回空只读 Map。
     */
    public Map<String, String> getAll(String type) {
        ensureLoaded();
        Map<String, String> byType = cache.get(type);
        return byType == null ? Collections.<String, String>emptyMap() : byType;
    }

    /**
     * 仅供测试清理缓存；同时复位 loaded 标志，下一次 get 会重新加载文件。
     * 生产环境不应调用：共享单例状态被清空会影响所有调用方。
     */
    public void resetForTest() {
        synchronized (loadLock) {
            cache = Collections.emptyMap();
            loaded = false;
            loadCount.set(0);
        }
    }

    /** 测试辅助：观察实际读取字典文件的次数。 */
    int loadCountForTest() {
        return loadCount.get();
    }

    private void ensureLoaded() {
        if (loaded) {
            return;
        }
        synchronized (loadLock) {
            if (!loaded) {
                cache = readDictionary();
                loaded = true;
                loadCount.incrementAndGet();
                System.out.println("[DictCache] 首次加载字典文件 " + DICT_FILE
                        + "，类型数=" + cache.size());
            }
        }
    }

    private Map<String, Map<String, String>> readDictionary() {
        Map<String, LinkedHashMap<String, String>> mutable =
                new LinkedHashMap<String, LinkedHashMap<String, String>>();
        try (BufferedReader reader = Files.newBufferedReader(DICT_FILE, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            boolean headerSeen = false;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", 3);
                if (parts.length < 3) {
                    throw new IllegalArgumentException(
                            "字典文件第 " + lineNo + " 行格式非法，应为 type,code,name: " + line);
                }
                String type = unquote(parts[0].trim());
                String code = unquote(parts[1].trim());
                String name = unquote(parts[2].trim());
                if (!headerSeen && "type".equals(type) && "code".equals(code) && "name".equals(name)) {
                    headerSeen = true;
                    continue;
                }
                if (type.isEmpty() || code.isEmpty()) {
                    throw new IllegalArgumentException("字典文件第 " + lineNo + " 行 type/code 不能为空");
                }
                LinkedHashMap<String, String> byCode = mutable.get(type);
                if (byCode == null) {
                    byCode = new LinkedHashMap<String, String>();
                    mutable.put(type, byCode);
                }
                byCode.put(code, name);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("加载字典文件失败: " + DICT_FILE, e);
        }

        Map<String, Map<String, String>> immutable = new LinkedHashMap<String, Map<String, String>>();
        for (Map.Entry<String, LinkedHashMap<String, String>> entry : mutable.entrySet()) {
            immutable.put(entry.getKey(), Collections.unmodifiableMap(
                    new LinkedHashMap<String, String>(entry.getValue())));
        }
        return Collections.unmodifiableMap(immutable);
    }

    private static String unquote(String value) {
        if (value.length() >= 2 && value.charAt(0) == '"' && value.charAt(value.length() - 1) == '"') {
            return value.substring(1, value.length() - 1).replace("\"\"", "\"");
        }
        return value;
    }
}
