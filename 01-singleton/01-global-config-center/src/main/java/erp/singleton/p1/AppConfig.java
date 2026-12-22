package erp.singleton.p1;

import java.util.*;
import java.nio.file.*;

/**
 * 全局唯一的配置访问点
 */
public final class AppConfig {
    private static volatile AppConfig instance;
    private volatile Map<String, String> props = Collections.emptyMap();
    private final Path configPath = Paths.get("data/config.properties");

    private AppConfig() {
        // TODO: 加载配置文件；构造器里判断 instance 是否已存在，存在就抛 IllegalStateException（防反射破坏单例）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public static AppConfig getInstance() {
        // TODO: 懒加载 + 双重检查锁定，保证只创建一次
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String get(String key) {
        // TODO: 取不到返回 null 或抛异常，二选一并在注释里说明
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String get(String key, String def) {
        // TODO: 缺失返回默认值
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int getInt(String key, int def) {
        // TODO: 解析失败要有明确异常信息（带上 key 和原始值）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean getBoolean(String key, boolean def) {
        // TODO: 支持 true/false/1/0/yes/no
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void reload() {
        // TODO: 重新加载配置文件，注意并发安全
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
