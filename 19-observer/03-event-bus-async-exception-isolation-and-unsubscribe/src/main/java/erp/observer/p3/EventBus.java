package erp.observer.p3;

import java.util.*;
import java.util.concurrent.*;

/**
 * 事件总线
 */
public class EventBus {
    private final Map<Class<?>, List<EventListener>> registry = new ConcurrentHashMap<Class<?>, List<EventListener>>();
    private final ExecutorService pool;
    private final boolean async;

    public EventBus(boolean async) {
        // TODO: async 时创建固定大小线程池，否则 pool 为 null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void subscribe(Class<?> type, EventListener listener) {
        // TODO: 线程安全地追加，拒绝重复
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void unsubscribe(Class<?> type, EventListener listener) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void publish(Object event) {
        // TODO: 找 type 的监听器副本，逐个调用；单个别监听器异常要 catch 并打印
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int listenerCount(Class<?> type) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void shutdown() {
        // TODO: 关闭线程池并等待 5 秒
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
