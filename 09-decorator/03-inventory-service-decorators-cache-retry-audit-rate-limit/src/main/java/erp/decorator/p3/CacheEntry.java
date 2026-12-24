package erp.decorator.p3;

/** 缓存项（值 + 过期时间）。 */
public class CacheEntry {
    private final int value;
    private final long expireAt;

    public CacheEntry(int value, long ttlMillis) {
        if (ttlMillis < 0) {
            throw new IllegalArgumentException("ttlMillis 不能为负数");
        }
        this.value = value;
        this.expireAt = System.currentTimeMillis() + ttlMillis;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() >= expireAt;
    }

    public int getValue() {
        return value;
    }
}
