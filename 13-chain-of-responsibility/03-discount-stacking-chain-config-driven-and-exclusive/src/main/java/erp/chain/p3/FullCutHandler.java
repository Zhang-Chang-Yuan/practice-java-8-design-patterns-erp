package erp.chain.p3;

/**
 * 满减
 */
public class FullCutHandler extends DiscountHandler {
    protected void doHandle(DiscountContext ctx) {
        // TODO: 满 1000 减 100，最多 2 次
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String ruleName() {
        // TODO: 返回 FULL_CUT
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
