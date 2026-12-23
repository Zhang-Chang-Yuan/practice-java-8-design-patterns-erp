package erp.singleton.p1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.nio.file.*;

/**
 * 全局唯一的配置访问点
 */
public final class AppConfig {
    private static volatile AppConfig instance;
    private volatile Map<String, String> props = Collections.emptyMap();
    private final Path configPath = Paths.get("data/config.properties");

    private final Object reloadLock = new Object();

    private AppConfig() {
        // TODO: 加载配置文件；构造器里判断 instance 是否已存在，存在就抛 IllegalStateException（防反射破坏单例）
        if (instance != null) {
            throw new IllegalStateException("AppConfig 已初始化，禁止通过反射创建新实例");
        }
        this.props = loadProperties();
    }

    public static AppConfig getInstance() {
        // TODO: 懒加载 + 双重检查锁定，保证只创建一次
        AppConfig local = instance;
        if (local == null) {
            synchronized (AppConfig.class) {
                local = instance;
                if (local == null) {
                    local = new AppConfig();
                    instance = local;
                }
            }
        }
        return local;
    }

    public String get(String key) {
        // TODO: 取不到返回 null 或抛异常，二选一并在注释里说明
        keyIsNull(key);
        return props.get(key);
    }

    public String get(String key, String def) {
        // TODO: 缺失返回默认值
        keyIsNull(key);
        return props.getOrDefault(key, def);
    }

    public int getInt(String key, int def) {
        // TODO: 解析失败要有明确异常信息（带上 key 和原始值）
        keyIsNull(key);

        String value = props.get(key);
        if (null == value) {
            return def;
        }

        int number;
        try {
            number = Integer.parseInt(value.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "配置项 [" + key + "] 的值 [" + value + "] 不是合法整数", e);
        }
        return number;
    }

    public boolean getBoolean(String key, boolean def) {
        // TODO: 支持 true/false/1/0/yes/no
        keyIsNull(key);

        String value = props.get(key);
        if (null == value) {
            return def;
        }

        String normalized = value.trim().toLowerCase(Locale.ROOT);
        return switch (normalized) {
            case "true", "1", "yes" -> true;
            case "false", "0", "no" -> false;
            default -> throw new IllegalArgumentException(
                    "配置项 [" + key + "] 的值 [" + value + "] 不是合法布尔值（支持 true/false/1/0/yes/no）");
        };
    }

    public void reload() {
        // TODO: 重新加载配置文件，注意并发安全
        synchronized (reloadLock) {
            this.props = loadProperties();
        }
    }

    private static void keyIsNull(String key) {
        if (null == key) {
            throw new IllegalArgumentException("key 不能为空");
        }
    }

    private Map<String, String> loadProperties() {
        // 1. 新建 Properties（绝不碰当前实例的 props）
        Properties properties = new Properties();

        // 2. try-with-resources 打开 Reader，UTF-8 解码，自动关闭句柄
        try (BufferedReader reader = Files.newBufferedReader(configPath, StandardCharsets.UTF_8)) {
            properties.load(reader);
        } catch (IOException e) {
            // 5. IO 异常统一包装，异常信息带上 configPath，方便定位
            throw new UncheckedIOException("加载配置文件失败: " + configPath, e);
        }

        // 3. 转成 Map<String, String>，遍历 stringPropertyNames() 放入 HashMap
        Map<String, String> map = new HashMap<>();
        for (String name : properties.stringPropertyNames()) {
            map.put(name, properties.getProperty(name));
        }

        // 4. 返回不可变 Map
        return Collections.unmodifiableMap(map);
    }
}
