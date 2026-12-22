package erp.observer.p2;

/**
 * 告警观察者（带优先级与延迟）
 */
public interface StockObserver {
    /** TODO: 数值越小越先发 */
    int priority();

    /** TODO: 创建后多久才发 */
    long delayMillis();

    /** TODO: 是否关心该告警 */
    boolean supports(StockAlert a);

    /** TODO: 通道名 */
    String channel();

    /** TODO: 发送 */
    void onLowStock(StockAlert a);
}
