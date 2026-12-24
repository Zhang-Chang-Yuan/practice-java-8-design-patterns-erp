package erp.mediator.p2;

import java.util.HashSet;
import java.util.Set;

/** MES（扣线边库存，只上线 M001）。 */
public class MesSystem extends SubSystem {
    private final Set<String> onlineItems = new HashSet<String>();

    public MesSystem(ShipmentMediator mediator) {
        super(mediator, "MES");
        onlineItems.add("M001");
    }

    public boolean handle(ShipmentOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("order 不能为空");
        }
        if (!onlineItems.contains(order.getItemCode())) {
            lastError = "物料未上线: " + order.getItemCode();
            System.out.println("[MES] " + lastError);
            return false;
        }
        lastError = "";
        System.out.println("[MES] 扣减线边库存 " + order.getItemCode()
                + " x" + order.getQty());
        return true;
    }

    public void rollback(ShipmentOrder order) {
        if (order != null) {
            System.out.println("[MES] 回滚订单 " + order.getOrderNo()
                    + ": 恢复线边库存 " + order.getItemCode() + " +" + order.getQty());
        }
    }
}
