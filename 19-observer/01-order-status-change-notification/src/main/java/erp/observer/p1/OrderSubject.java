package erp.observer.p1;

/** 订单主题。 */
public interface OrderSubject {
    void attach(OrderObserver o);

    void detach(OrderObserver o);

    void notifyAll(OrderEvent e);
}
