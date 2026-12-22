package erp.decorator.p3;

/**
 * 限流装饰器（令牌桶）
 */
public class RateLimitDecorator extends AbstractStockDecorator {
    private final int permitsPerSecond;
    private long windowStart = System.currentTimeMillis();
    private int count;

    public RateLimitDecorator(StockQueryService delegate, int permitsPerSecond) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int query(String item, String wh) {
        // TODO: 窗口内超过配额抛 RateLimitException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void deduct(String item, String wh, int qty) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
