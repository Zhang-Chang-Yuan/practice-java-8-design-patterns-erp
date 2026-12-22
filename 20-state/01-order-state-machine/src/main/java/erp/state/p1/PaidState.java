package erp.state.p1;

import java.util.*;

/**
 * 已付款
 */
public class PaidState implements OrderState {
    public void pay(Order order) {
        // TODO: 抛异常（重复付款）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void ship(Order order) {
        // TODO: 切到 SHIPPED
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void cancel(Order order) {
        // TODO: 切到 CANCELLED（需要退款，打印提示）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void complete(Order order) {
        // TODO: 抛异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> allowedActions() {
        // TODO: ship/cancel
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
