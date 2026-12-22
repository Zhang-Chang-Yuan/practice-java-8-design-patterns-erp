package erp.observer.p1;

/**
 * 主题
 */
public interface OrderSubject {
    /** TODO: 注册 */
    void attach(OrderObserver o);

    /** TODO: 注销 */
    void detach(OrderObserver o);

    /** TODO: 通知全部 */
    void notifyAll(OrderEvent e);
}
