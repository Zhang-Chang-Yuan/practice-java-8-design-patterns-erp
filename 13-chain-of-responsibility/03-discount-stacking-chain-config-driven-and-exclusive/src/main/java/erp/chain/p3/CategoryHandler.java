package erp.chain.p3;

/**
 * 品类折扣
 */
public class CategoryHandler extends DiscountHandler {
    protected void doHandle(DiscountContext ctx) {
        // TODO: 家电类 9 折（品类从 ctx 取，可在构造器传入）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String ruleName() {
        // TODO: 返回 CATEGORY
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
