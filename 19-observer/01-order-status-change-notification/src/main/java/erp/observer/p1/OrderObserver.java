package erp.observer.p1;

/** 订单观察者。 */
public interface OrderObserver {
    void onStatusChanged(OrderEvent e);

    String name();
}
