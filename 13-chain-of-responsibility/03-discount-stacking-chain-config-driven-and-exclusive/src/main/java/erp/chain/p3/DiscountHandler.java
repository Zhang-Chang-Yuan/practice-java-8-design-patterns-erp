package erp.chain.p3;

/**
 * 折扣处理器
 */
public abstract class DiscountHandler {
    protected DiscountHandler next;

    public DiscountHandler setNext(DiscountHandler next) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void handle(DiscountContext ctx) {
        // TODO: 未终止则处理并转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 具体折扣逻辑 */
    protected abstract void doHandle(DiscountContext ctx);

    /** TODO: 规则名，与配置文件对应 */
    public abstract String ruleName();
}
