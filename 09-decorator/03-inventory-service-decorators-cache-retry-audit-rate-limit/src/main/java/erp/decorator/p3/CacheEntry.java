package erp.decorator.p3;

/**
 * 缓存项（值 + 过期时间）
 */
public class CacheEntry {
    private final int value;
    private final long expireAt;

    public CacheEntry(int value, long ttlMillis) {
        // TODO: expireAt = 当前时间 + ttl
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isExpired() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int getValue() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
