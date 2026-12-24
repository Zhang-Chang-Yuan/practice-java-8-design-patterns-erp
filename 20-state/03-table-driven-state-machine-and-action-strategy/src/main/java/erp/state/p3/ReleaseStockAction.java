package erp.state.p3;

/** 释放库存动作。 */
public class ReleaseStockAction implements Action {
    public void execute(TransitionContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        System.out.println("[Action:releaseStock] 订单 " + ctx.getOrderNo()
                + " 释放库存");
        ctx.recordAction("releaseStock");
    }
}
