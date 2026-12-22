package erp.observer.p1;

/**
 * 观察者
 */
public interface OrderObserver {
    /** TODO: 状态变更回调 */
    void onStatusChanged(OrderEvent e);

    /** TODO: 观察者名 */
    String name();
}
