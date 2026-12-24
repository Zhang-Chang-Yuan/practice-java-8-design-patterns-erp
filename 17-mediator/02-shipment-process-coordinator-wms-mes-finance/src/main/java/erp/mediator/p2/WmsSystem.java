package erp.mediator.p2;

import java.util.HashMap;
import java.util.Map;

/** WMS（拣货出库）。 */
public class WmsSystem extends SubSystem {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();

    public WmsSystem(ShipmentMediator mediator) {
        super(mediator, "WMS");
        stock.put("M001", Integer.valueOf(5));
        // M002 作为额外样例库存：用于演示 WMS 成功后 MES 因物料未上线失败并回滚 WMS
        stock.put("M002", Integer.valueOf(5));
    }

    public boolean handle(ShipmentOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("order 不能为空");
        }
        int current = getStock(order.getItemCode());
        if (current < order.getQty()) {
            lastError = "库存不足: item=" + order.getItemCode()
                    + ", 当前=" + current + ", 需要=" + order.getQty();
            System.out.println("[WMS] " + lastError);
            return false;
        }
        stock.put(order.getItemCode(), Integer.valueOf(current - order.getQty()));
        lastError = "";
        System.out.println("[WMS] 拣货出库 " + order.getItemCode() + " x" + order.getQty()
                + "，剩余=" + stock.get(order.getItemCode()));
        return true;
    }

    public void rollback(ShipmentOrder order) {
        if (order == null) {
            return;
        }
        int current = getStock(order.getItemCode());
        stock.put(order.getItemCode(), Integer.valueOf(current + order.getQty()));
        System.out.println("[WMS] 回滚订单 " + order.getOrderNo() + ": 恢复 "
                + order.getItemCode() + " +" + order.getQty()
                + "，当前=" + stock.get(order.getItemCode()));
    }

    public int getStock(String itemCode) {
        Integer value = stock.get(itemCode);
        return value == null ? 0 : value.intValue();
    }
}
