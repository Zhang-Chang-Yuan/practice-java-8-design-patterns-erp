package erp.chain.p3;

/** 折扣处理器抽象：未终止时处理当前规则并转发给 next。 */
public abstract class DiscountHandler {
    protected DiscountHandler next;

    /** 返回 next，方便写成 h1.setNext(h2).setNext(h3)。 */
    public DiscountHandler setNext(DiscountHandler next) {
        this.next = next;
        return next;
    }

    public void handle(DiscountContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("DiscountContext 不能为空");
        }
        if (ctx.isStopped()) {
            return;
        }
        doHandle(ctx);
        if (!ctx.isStopped() && next != null) {
            next.handle(ctx);
        }
    }

    protected abstract void doHandle(DiscountContext ctx);

    public abstract String ruleName();
}
