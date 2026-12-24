package erp.state.p1;

import java.util.Set;

/** 订单状态。 */
public interface OrderState {
    void pay(Order order);

    void ship(Order order);

    void cancel(Order order);

    void complete(Order order);

    String name();

    Set<String> allowedActions();

    /** 统一构造非法操作异常，消息必须含当前状态、操作、允许动作。 */
    default IllegalStateException illegal(String action, Order order) {
        return new IllegalStateException("当前状态 " + name() + " 不允许操作 " + action
                + "，允许的操作: " + allowedActions()
                + "，订单=" + (order == null ? "null" : order.getOrderNo()));
    }
}
