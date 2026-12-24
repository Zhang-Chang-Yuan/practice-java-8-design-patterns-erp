package erp.state.p3;

/** 退款动作。 */
public class RefundAction implements Action {
    public void execute(TransitionContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        System.out.println("[Action:refund] 订单 " + ctx.getOrderNo()
                + " 退款金额=" + ctx.getAmount().toPlainString());
        ctx.recordAction("refund");
    }
}
