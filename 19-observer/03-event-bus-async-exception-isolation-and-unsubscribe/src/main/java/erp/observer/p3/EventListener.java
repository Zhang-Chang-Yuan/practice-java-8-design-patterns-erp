package erp.observer.p3;

/** 事件监听器。 */
public interface EventListener {
    void onEvent(Object event);

    /** 监听器名（日志用）。 */
    String name();
}
