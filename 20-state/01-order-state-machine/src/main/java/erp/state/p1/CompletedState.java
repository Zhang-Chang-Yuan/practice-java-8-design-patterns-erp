package erp.state.p1;

import java.util.Collections;
import java.util.Set;

/** 已完成：终态。 */
public class CompletedState implements OrderState {
    public void pay(Order order) {
        throw illegal("pay", order);
    }

    public void ship(Order order) {
        throw illegal("ship", order);
    }

    public void cancel(Order order) {
        throw illegal("cancel", order);
    }

    public void complete(Order order) {
        throw illegal("complete", order);
    }

    public String name() {
        return "已完成";
    }

    public Set<String> allowedActions() {
        return Collections.emptySet();
    }
}
