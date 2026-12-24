package erp.flyweight.p1;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 物料享元工厂：按 code 缓存并复用不可变 MaterialFlyweight。
 * 未知物料编码抛 IllegalArgumentException，不进入缓存。
 */
public class MaterialFactory {
    private static final Map<String, String[]> MASTER_DATA = new HashMap<String, String[]>();

    static {
        for (int i = 1; i <= 20; i++) {
            String code = String.format("M%03d", i);
            MASTER_DATA.put(code, new String[]{"物料" + i, "SPEC-" + i, "件"});
        }
    }

    private final Map<String, MaterialFlyweight> cache =
            new ConcurrentHashMap<String, MaterialFlyweight>();
    private final AtomicInteger hit = new AtomicInteger();
    private final AtomicInteger miss = new AtomicInteger();

    public MaterialFlyweight get(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("物料编码不能为空");
        }
        String key = code.trim();
        MaterialFlyweight cached = cache.get(key);
        if (cached != null) {
            hit.incrementAndGet();
            return cached;
        }
        synchronized (this) {
            cached = cache.get(key);
            if (cached != null) {
                hit.incrementAndGet();
                return cached;
            }
            String[] data = MASTER_DATA.get(key);
            if (data == null) {
                throw new IllegalArgumentException("未知物料编码: " + code);
            }
            MaterialFlyweight created = new MaterialFlyweight(
                    key, data[0], data[1], data[2], new BigDecimal("0.13"));
            cache.put(key, created);
            miss.incrementAndGet();
            return created;
        }
    }

    public int cacheSize() {
        return cache.size();
    }

    public double hitRate() {
        int total = hit.get() + miss.get();
        if (total == 0) {
            return 0.0;
        }
        return (double) hit.get() / (double) total;
    }

    public int hitCount() {
        return hit.get();
    }

    public int missCount() {
        return miss.get();
    }

    /** 加分项：主数据变更时可主动清缓存；清空后再次 get 会重新创建。 */
    public synchronized void clear() {
        cache.clear();
    }
}
