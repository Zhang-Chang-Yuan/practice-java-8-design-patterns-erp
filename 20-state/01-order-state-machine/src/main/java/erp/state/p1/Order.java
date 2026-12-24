package erp.state.p1;

/** 订单（Context）：只委托状态，不含状态判断 if。 */
public class Order {
    private final String orderNo;
    private OrderState state;

    public Order(String orderNo) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        this.orderNo = orderNo.trim();
        this.state = new PendingPaymentState();
        System.out.println("订单 " + this.orderNo + " 初始状态: " + state.name());
    }

    public void pay() {
        state.pay(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public void complete() {
        state.complete(this);
    }

    public void setState(OrderState state) {
        if (state == null) {
            throw new IllegalArgumentException("state 不能为空");
        }
        String oldName = this.state == null ? "无" : this.state.name();
        this.state = state;
        System.out.println("[" + orderNo + "] 状态变更: " + oldName + " -> " + state.name());
    }

    public OrderState getState() {
        return state;
    }

    public String getOrderNo() {
        return orderNo;
    }
}
