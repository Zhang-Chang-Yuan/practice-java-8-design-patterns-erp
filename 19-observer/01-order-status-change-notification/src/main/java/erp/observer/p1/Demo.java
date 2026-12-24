package erp.observer.p1;

import java.math.BigDecimal;

/** 订单状态变更通知验收演示。 */
public class Demo {
    public static void main(String[] args) {
        Order order = new Order("SO20261201", new BigDecimal("1200.00"));
        CustomerNotifier customer = new CustomerNotifier();
        WarehouseNotifier warehouse = new WarehouseNotifier();
        FinanceNotifier finance = new FinanceNotifier();

        order.attach(customer);
        order.attach(customer); // 重复 attach 只通知一次
        order.attach(warehouse);
        order.attach(finance);
        check(order.observerCount() == 3, "重复 attach 后观察者数量应为 3，实际=" + order.observerCount());

        order.changeStatus("PAID");
        check(customer.getReceivedStatuses().size() == 1,
                "重复 attach 不应重复通知，实际收到=" + customer.getReceivedStatuses());
        check(warehouse.getPreparationCount() == 1, "PAID 时应生成备货单");
        check(finance.getInvoiceCount() == 1, "PAID 时应开票");
        System.out.println("PAID 后: customer=" + customer.getReceivedStatuses()
                + ", warehousePrep=" + warehouse.getPreparationCount()
                + ", invoice=" + finance.getInvoiceCount());

        order.changeStatus("SHIPPED");
        check(customer.getReceivedStatuses().size() == 2,
                "SHIPPED 时客户应收到通知");
        check(warehouse.getPreparationCount() == 1, "SHIPPED 时仓库不应重复生成备货单");
        check(finance.getInvoiceCount() == 1, "SHIPPED 时财务状态过滤应生效，不再开票");
        System.out.println("SHIPPED 后: customer=" + customer.getReceivedStatuses()
                + ", warehousePrep=" + warehouse.getPreparationCount()
                + ", invoice=" + finance.getInvoiceCount());

        // 回调中 detach 自己：notifyAll 遍历副本，不抛 CME，且不影响同批次其它观察者
        Order selfOrder = new Order("SO-SELF", new BigDecimal("500.00"));
        final SelfRemovingObserver self = new SelfRemovingObserver(selfOrder);
        FinanceNotifier finance2 = new FinanceNotifier();
        selfOrder.attach(self);
        selfOrder.attach(finance2);
        selfOrder.changeStatus("PAID");
        check(self.calls == 1, "自注销观察者应被调用一次");
        check(finance2.getInvoiceCount() == 1,
                "副本遍历应保证同批次后续观察者仍收到通知");
        selfOrder.changeStatus("CANCELLED");
        check(self.calls == 1, "detach 后不应再收到后续事件");
        check(selfOrder.observerCount() == 1, "自注销后应只剩 finance2");
        System.out.println("[PASS] 回调中 detach 自己无 CME，后续事件不再通知");

        try {
            order.attach(null);
            throw new AssertionError("attach(null) 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            order.changeStatus(" ");
            throw new AssertionError("空状态应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 19-1 订单状态变更通知全部验收项通过");
    }

    private static final class SelfRemovingObserver implements OrderObserver {
        private final Order order;
        private int calls;

        SelfRemovingObserver(Order order) {
            this.order = order;
        }

        public void onStatusChanged(OrderEvent e) {
            calls++;
            order.detach(this);
        }

        public String name() {
            return "自注销观察者";
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
