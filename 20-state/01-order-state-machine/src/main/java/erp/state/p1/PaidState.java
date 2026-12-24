package erp.state.p1;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** 已付款：可发货或取消（取消需退款）。 */
public class PaidState implements OrderState {
    private static final Set<String> ALLOWED = Collections.unmodifiableSet(
            new LinkedHashSet<String>(Arrays.asList("ship", "cancel")));

    public void pay(Order order) {
        throw illegal("pay", order);
    }

    public void ship(Order order) {
        order.setState(new ShippedState());
    }

    public void cancel(Order order) {
        System.out.println("[退款提示] 订单 " + order.getOrderNo() + " 已付款，取消需退款");
        order.setState(new CancelledState());
    }

    public void complete(Order order) {
        throw illegal("complete", order);
    }

    public String name() {
        return "已付款";
    }

    public Set<String> allowedActions() {
        return ALLOWED;
    }
}
