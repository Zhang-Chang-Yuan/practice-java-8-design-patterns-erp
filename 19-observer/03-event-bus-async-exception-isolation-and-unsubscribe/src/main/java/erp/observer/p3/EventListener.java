package erp.observer.p3;

import java.util.*;

/**
 * 事件监听器
 */
public interface EventListener {
    /** TODO: 处理事件 */
    void onEvent(Object event);

    /** TODO: 监听器名（日志用） */
    String name();
}
