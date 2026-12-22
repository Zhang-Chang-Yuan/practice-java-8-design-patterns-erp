package erp.flyweight.p3;

import java.util.*;
import java.util.concurrent.*;
import java.nio.file.*;

/**
 * 权限享元工厂（懒加载 CSV）
 */
public class PermissionFactory {
    private final Map<String, FieldPermission> cache = new ConcurrentHashMap<String, FieldPermission>();
    private final Path file = Paths.get("data/permissions.csv");
    private volatile boolean loaded;

    public FieldPermission get(String role, String field) {
        // TODO: 未加载则先 load()；key 为 role+/'|/'+field；没有配置返回 VISIBLE 默认享元
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void load() {
        // TODO: 解析 CSV，注意并发下一个线程加载即可（双重检查或 synchronized）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int size() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
