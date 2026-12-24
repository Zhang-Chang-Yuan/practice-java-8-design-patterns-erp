package erp.flyweight.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/** 权限享元工厂：按 role|field 缓存，首次访问时懒加载 CSV。 */
public class PermissionFactory {
    private static final FieldPermission DEFAULT_VISIBLE =
            new FieldPermission("DEFAULT", FieldPermission.VISIBLE, "");

    private final Map<String, FieldPermission> cache =
            new ConcurrentHashMap<String, FieldPermission>();
    private final Path file = Paths.get("data/permissions.csv");
    private final Object loadLock = new Object();
    private final AtomicInteger loadCount = new AtomicInteger();
    private volatile boolean loaded;

    /**
     * 没有配置的身份返回共享的 VISIBLE 默认享元，不写入 cache，
     * 保证 size() 始终等于配置文件中的有效配置条数。
     */
    public FieldPermission get(String role, String field) {
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("role 不能为空");
        }
        if (field == null || field.trim().isEmpty()) {
            throw new IllegalArgumentException("field 不能为空");
        }
        ensureLoaded();
        FieldPermission permission = cache.get(key(role, field));
        return permission == null ? DEFAULT_VISIBLE : permission;
    }

    public void load() {
        ensureLoaded();
    }

    public int size() {
        ensureLoaded();
        return cache.size();
    }

    int loadCountForTest() {
        return loadCount.get();
    }

    private void ensureLoaded() {
        if (loaded) {
            return;
        }
        synchronized (loadLock) {
            if (!loaded) {
                loadInternal();
                loaded = true;
            }
        }
    }

    private void loadInternal() {
        Map<String, FieldPermission> loadedCache =
                new LinkedHashMap<String, FieldPermission>();
        int lineNo = 0;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] cols = trimmed.split(",", -1);
                if (cols.length < 3) {
                    throw new IllegalArgumentException("permissions.csv 第 " + lineNo
                            + " 行至少应有 3 列: " + line);
                }
                String role = cols[0].trim();
                String field = cols[1].trim();
                String maskRule = cols.length >= 4 ? cols[3].trim() : "";
                if ("role".equalsIgnoreCase(role) && "field".equalsIgnoreCase(field)) {
                    continue;
                }
                try {
                    FieldPermission permission = new FieldPermission(
                            field, cols[2].trim(), maskRule);
                    loadedCache.put(key(role, field), permission);
                } catch (RuntimeException e) {
                    throw new IllegalArgumentException("permissions.csv 第 " + lineNo
                            + " 行数据非法: " + line, e);
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("加载权限配置失败: " + file, e);
        }
        cache.clear();
        cache.putAll(loadedCache);
        loadCount.incrementAndGet();
        System.out.println("[PermissionFactory] 首次加载权限配置: " + file
                + "，共 " + loadedCache.size() + " 条");
    }

    private static String key(String role, String field) {
        return role.trim().toUpperCase(Locale.ROOT) + "|" + field.trim();
    }
}
