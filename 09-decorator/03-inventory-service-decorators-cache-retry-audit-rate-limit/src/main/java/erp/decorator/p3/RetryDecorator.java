package erp.decorator.p3;

/** 重试装饰器：读操作最多尝试 maxAttempts 次；非幂等写操作最多重试一次。 */
public class RetryDecorator extends AbstractStockDecorator {
    private final int maxAttempts;

    public RetryDecorator(StockQueryService delegate, int maxAttempts) {
        super(delegate);
        if (maxAttempts < 1) {
            throw new IllegalArgumentException("maxAttempts 必须 >= 1");
        }
        this.maxAttempts = maxAttempts;
    }

    public int query(String item, String wh) {
        RuntimeException last = null;
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                return delegate.query(item, wh);
            } catch (RuntimeException e) {
                last = e;
                System.out.println("[RETRY] query 第 " + attempt + "/" + maxAttempts
                        + " 次失败: " + e.getMessage());
            }
        }
        throw last;
    }

    /**
     * 写操作非幂等：盲目重试可能重复扣减。这里最多重试一次，仅适用于底层能保证
     * “异常发生在变更之前”或业务带幂等键的场景；生产写操作应优先靠补偿/幂等键。
     */
    public void deduct(String item, String wh, int qty) {
        try {
            delegate.deduct(item, wh, qty);
        } catch (RuntimeException first) {
            System.out.println("[RETRY] deduct 第 1 次失败: " + first.getMessage()
                    + "，非幂等写最多重试一次");
            try {
                delegate.deduct(item, wh, qty);
            } catch (RuntimeException second) {
                System.out.println("[RETRY] deduct 重试仍失败: " + second.getMessage());
                second.addSuppressed(first);
                throw second;
            }
        }
    }
}
