package erp.decorator.p3;

/** 限流装饰器：按 1 秒固定窗口计数，超限立即抛 RateLimitException，不排队。 */
public class RateLimitDecorator extends AbstractStockDecorator {
    private final int permitsPerSecond;
    private final Object lock = new Object();
    private long windowStart = System.currentTimeMillis();
    private int count;

    public RateLimitDecorator(StockQueryService delegate, int permitsPerSecond) {
        super(delegate);
        if (permitsPerSecond <= 0) {
            throw new IllegalArgumentException("permitsPerSecond 必须大于 0");
        }
        this.permitsPerSecond = permitsPerSecond;
    }

    public int query(String item, String wh) {
        acquirePermit();
        return delegate.query(item, wh);
    }

    public void deduct(String item, String wh, int qty) {
        acquirePermit();
        delegate.deduct(item, wh, qty);
    }

    public int currentWindowCount() {
        synchronized (lock) {
            return count;
        }
    }

    private void acquirePermit() {
        synchronized (lock) {
            long now = System.currentTimeMillis();
            if (now - windowStart >= 1000L) {
                windowStart = now;
                count = 0;
            }
            if (count >= permitsPerSecond) {
                throw new RateLimitException("限流: 每秒最多 " + permitsPerSecond
                        + " 次，当前窗口已放行 " + count + " 次");
            }
            count++;
        }
    }
}
