package erp.state.p1;

import java.util.*;

/**
 * 已发货
 */
public class ShippedState implements OrderState {
    public void pay(Order order) {
        // TODO: 抛异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void ship(Order order) {
        // TODO: 抛异常（重复发货）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void cancel(Order order) {
        // TODO: 抛异常（已发货不能取消）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void complete(Order order) {
        // TODO: 切到 COMPLETED
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> allowedActions() {
        // TODO: complete
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
