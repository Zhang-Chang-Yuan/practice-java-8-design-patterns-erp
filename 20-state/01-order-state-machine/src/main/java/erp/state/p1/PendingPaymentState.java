package erp.state.p1;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** 待付款：可付款或取消。 */
public class PendingPaymentState implements OrderState {
    private static final Set<String> ALLOWED = Collections.unmodifiableSet(
            new LinkedHashSet<String>(Arrays.asList("pay", "cancel")));

    public void pay(Order order) {
        order.setState(new PaidState());
    }

    public void ship(Order order) {
        throw illegal("ship", order);
    }

    public void cancel(Order order) {
        order.setState(new CancelledState());
    }

    public void complete(Order order) {
        throw illegal("complete", order);
    }

    public String name() {
        return "待付款";
    }

    public Set<String> allowedActions() {
        return ALLOWED;
    }
}
