package erp.state.p3;

/** 通知动作。 */
public class NotifyAction implements Action {
    public void execute(TransitionContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        System.out.println("[Action:notify] 订单 " + ctx.getOrderNo()
                + " 通知客户，金额=" + ctx.getAmount().toPlainString());
        ctx.recordAction("notify");
    }
}
