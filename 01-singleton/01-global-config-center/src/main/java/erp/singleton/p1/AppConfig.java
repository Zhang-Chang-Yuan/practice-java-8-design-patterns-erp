package erp.singleton.p1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

/**
 * 全局唯一的配置访问点。
 *
 * <p>单例实现选择双重检查锁定（DCL）。实例字段使用 volatile，保证构造完成后的
 * 安全发布；getInstance() 只在首次创建时进入同步块，get() 完全无锁。</p>
 */
public final class AppConfig {
    private static final Path CONFIG_PATH = Paths.get("data/config.properties");

    private static volatile AppConfig instance;

    /** 不可变配置快照；reload 时整体替换引用，读线程不会看到半成品。 */
    private volatile Map<String, String> props = Collections.emptyMap();

    /** 只用于把并发 reload 串行化，不影响 get()。 */
    private final Object reloadLock = new Object();

    private AppConfig() {
        // 反射防护：已有实例时禁止再构造。getInstance 中先 new 再赋值给 instance，
        // 因此正常首次创建时这里看到的 instance 为 null。
        if (instance != null) {
            throw new IllegalStateException("AppConfig 已初始化，禁止通过反射创建新实例");
        }
        this.props = loadProperties();
    }

    public static AppConfig getInstance() {
        AppConfig local = instance;
        if (local == null) {
            synchronized (AppConfig.class) {
                local = instance;
                if (local == null) {
                    local = new AppConfig();
                    instance = local;
                    System.out.println("[AppConfig] 首次初始化完成，已加载 " + local.props.size() + " 项配置");
                }
            }
        }
        return local;
    }

    /**
     * 读取配置；key 不存在返回 null。key 为 null 属于非法调用，抛 IllegalArgumentException。
     */
    public String get(String key) {
        requireKey(key);
        return props.get(key);
    }

    /**
     * 读取配置；key 不存在返回 def。key 不存在与值为空字符串严格区分。
     */
    public String get(String key, String def) {
        requireKey(key);
        Map<String, String> snapshot = props;
        String value = snapshot.get(key);
        return value == null ? def : value;
    }

    /**
     * 读取整数配置；key 不存在返回 def，值存在但不是合法整数时抛 IllegalArgumentException。
     */
    public int getInt(String key, int def) {
        requireKey(key);
        String raw = props.get(key);
        if (raw == null) {
            return def;
        }
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "配置项 [" + key + "] 的值 [" + raw + "] 不是合法整数", e);
        }
    }

    /**
     * 读取布尔配置；支持 true/false/1/0/yes/no（忽略大小写和首尾空白）。
     * key 不存在返回 def，存在但值非法时抛 IllegalArgumentException。
     */
    public boolean getBoolean(String key, boolean def) {
        requireKey(key);
        String raw = props.get(key);
        if (raw == null) {
            return def;
        }
        String normalized = raw.trim().toLowerCase(Locale.ROOT);
        if ("true".equals(normalized) || "1".equals(normalized) || "yes".equals(normalized)) {
            return true;
        }
        if ("false".equals(normalized) || "0".equals(normalized) || "no".equals(normalized)) {
            return false;
        }
        throw new IllegalArgumentException(
                "配置项 [" + key + "] 的值 [" + raw + "] 不是合法布尔值（支持 true/false/1/0/yes/no）");
    }

    /**
     * 返回当前配置的只读视图。
     */
    public Map<String, String> getAll() {
        return props;
    }

    /**
     * 重新加载配置文件。先完整构建新 Map，再一次性替换 volatile 引用；
     * 如果读取失败，旧配置保持不变。
     */
    public void reload() {
        synchronized (reloadLock) {
            this.props = loadProperties();
        }
    }

    private static void requireKey(String key) {
        if (key == null) {
            throw new IllegalArgumentException("配置 key 不能为空");
        }
    }

    private Map<String, String> loadProperties() {
        Properties properties = new Properties();
        try (BufferedReader reader = Files.newBufferedReader(CONFIG_PATH, StandardCharsets.UTF_8)) {
            properties.load(reader);
        } catch (IOException e) {
            throw new UncheckedIOException("加载配置文件失败: " + CONFIG_PATH, e);
        }

        Map<String, String> map = new HashMap<String, String>();
        for (String name : properties.stringPropertyNames()) {
            map.put(name, properties.getProperty(name));
        }
        return Collections.unmodifiableMap(map);
    }
}
