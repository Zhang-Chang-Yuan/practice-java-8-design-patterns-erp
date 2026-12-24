package erp.state.p1;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** 已发货：只能完成。 */
public class ShippedState implements OrderState {
    private static final Set<String> ALLOWED = Collections.unmodifiableSet(
            new LinkedHashSet<String>(Collections.singletonList("complete")));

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
        order.setState(new CompletedState());
    }

    public String name() {
        return "已发货";
    }

    public Set<String> allowedActions() {
        return ALLOWED;
    }
}
