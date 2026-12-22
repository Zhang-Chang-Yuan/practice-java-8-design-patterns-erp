package erp.state.p1;

import java.util.*;

/**
 * 已完成
 */
public class CompletedState implements OrderState {
    public void pay(Order order) {
        // TODO: 抛异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void ship(Order order) {
        // TODO: 抛异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void cancel(Order order) {
        // TODO: 抛异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void complete(Order order) {
        // TODO: 抛异常（已完成）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> allowedActions() {
        // TODO: 空集合
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
