package erp.observer.p2;

/** 告警观察者：带优先级、延迟与支持条件。 */
public interface StockObserver {
    /** 数值越小越先发。 */
    int priority();

    /** 告警创建后多久才允许发送。 */
    long delayMillis();

    /** 是否关心该告警。 */
    boolean supports(StockAlert a);

    /** 通道名。 */
    String channel();

    /** 发送并标记已通知。 */
    void onLowStock(StockAlert a);
}
