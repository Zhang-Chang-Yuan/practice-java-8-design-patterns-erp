package erp.mediator.p2;

/** 财务（生成应收）。 */
public class FinanceSystem extends SubSystem {
    public FinanceSystem(ShipmentMediator mediator) {
        super(mediator, "财务");
    }

    public boolean handle(ShipmentOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("order 不能为空");
        }
        lastError = "";
        System.out.println("[财务] 按订单 " + order.getOrderNo()
                + " 生成应收金额=" + order.getAmount().toPlainString());
        return true;
    }

    public void rollback(ShipmentOrder order) {
        if (order != null) {
            System.out.println("[财务] 回滚订单 " + order.getOrderNo() + ": 冲销应收");
        }
    }
}
