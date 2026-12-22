package erp.state.p1;

import java.util.*;

/**
 * 订单状态
 */
public interface OrderState {
    /** TODO: 付款 */
    void pay(Order order);

    /** TODO: 发货 */
    void ship(Order order);

    /** TODO: 取消 */
    void cancel(Order order);

    /** TODO: 完成 */
    void complete(Order order);

    /** TODO: 状态名 */
    String name();

    /** TODO: 允许的动作 */
    Set<String> allowedActions();
}
