package erp.decorator.p3;

/**
 * 重试装饰器
 */
public class RetryDecorator extends AbstractStockDecorator {
    private final int maxAttempts;

    public RetryDecorator(StockQueryService delegate, int maxAttempts) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int query(String item, String wh) {
        // TODO: 失败重试 maxAttempts 次，仍失败抛最后一次异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void deduct(String item, String wh, int qty) {
        // TODO: 重试要小心：非幂等写操作最多重试一次，并在注释说明
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
