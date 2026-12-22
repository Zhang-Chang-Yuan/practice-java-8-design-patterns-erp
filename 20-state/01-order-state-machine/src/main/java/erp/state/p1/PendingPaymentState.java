package erp.state.p1;

import java.util.*;

/**
 * 待付款
 */
public class PendingPaymentState implements OrderState {
    public void pay(Order order) {
        // TODO: 切到 PAID
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void ship(Order order) {
        // TODO: 抛 IllegalStateException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void cancel(Order order) {
        // TODO: 切到 CANCELLED（无需退款）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void complete(Order order) {
        // TODO: 抛 IllegalStateException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> allowedActions() {
        // TODO: pay/cancel
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
