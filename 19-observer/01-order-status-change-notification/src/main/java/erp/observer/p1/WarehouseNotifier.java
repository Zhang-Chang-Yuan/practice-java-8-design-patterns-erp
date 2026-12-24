package erp.observer.p1;

/** 仓库通知（仅在 PAID 时生成备货单）。 */
public class WarehouseNotifier implements OrderObserver {
    private int preparationCount;

    public void onStatusChanged(OrderEvent e) {
        if (!"PAID".equals(e.getToStatus())) {
            return;
        }
        preparationCount++;
        System.out.println("[WAREHOUSE] 仓库：订单 " + e.getOrderNo()
                + " 已支付，生成备货单");
    }

    public String name() {
        return "仓库备货";
    }

    public int getPreparationCount() {
        return preparationCount;
    }
}
