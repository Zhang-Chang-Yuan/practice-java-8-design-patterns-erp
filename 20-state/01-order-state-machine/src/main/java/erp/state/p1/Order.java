package erp.state.p1;

/**
 * 订单（Context）
 */
public class Order {
    private final String orderNo;
    private OrderState state;

    public Order(String orderNo) {
        // TODO: 初始状态 PendingPaymentState
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void pay() {
        // TODO: 委托给 state
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void ship() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void cancel() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void complete() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setState(OrderState state) {
        // TODO: 打印 旧 -> 新
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public OrderState getState() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getOrderNo() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
