package erp.decorator.p3;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** 本地缓存装饰器：读缓存 5 秒，写操作穿透并失效对应 key。 */
public class CacheDecorator extends AbstractStockDecorator {
    private static final long TTL_MILLIS = 5000L;

    private final Map<String, CacheEntry> cache =
            new ConcurrentHashMap<String, CacheEntry>();

    public CacheDecorator(StockQueryService delegate) {
        super(delegate);
    }

    public int query(String item, String wh) {
        requireItemAndWarehouse(item, wh);
        String key = key(item, wh);
        CacheEntry entry = cache.get(key);
        if (entry != null) {
            if (!entry.isExpired()) {
                return entry.getValue();
            }
            cache.remove(key, entry);
        }
        int value = delegate.query(item, wh);
        cache.put(key, new CacheEntry(value, TTL_MILLIS));
        return value;
    }

    public void deduct(String item, String wh, int qty) {
        requireItemAndWarehouse(item, wh);
        // 写操作永不读缓存：直接穿透到底层，成功后让对应缓存失效
        delegate.deduct(item, wh, qty);
        cache.remove(key(item, wh));
    }

    public int cacheSize() {
        return cache.size();
    }

    private static String key(String item, String wh) {
        return wh + "|" + item;
    }

    private static void requireItemAndWarehouse(String item, String wh) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (wh == null || wh.trim().isEmpty()) {
            throw new IllegalArgumentException("wh 不能为空");
        }
    }
}
