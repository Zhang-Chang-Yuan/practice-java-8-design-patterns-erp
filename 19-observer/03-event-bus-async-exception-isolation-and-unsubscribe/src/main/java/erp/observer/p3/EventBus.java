package erp.observer.p3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 事件总线：支持同步/异步发布、精确事件类型匹配、单监听器异常隔离与退订。
 *
 * 类型匹配说明：这里使用 event.getClass() 精确匹配，原因是业务事件类型明确，
 * 避免父类监听器意外消费子类事件，同时查找为 O(1)。若需要父类/接口匹配，
 * 可在 publish 时沿 getSuperclass()/getInterfaces() 向上查找，或在 subscribe
 * 时把监听器展开注册到所有父类型上。
 */
public class EventBus {
    private static final AtomicInteger THREAD_SEQ = new AtomicInteger(1);

    private final Map<Class<?>, List<EventListener>> registry =
            new ConcurrentHashMap<Class<?>, List<EventListener>>();
    private final List<String> logs = new CopyOnWriteArrayList<String>();
    private final ExecutorService pool;
    private final boolean async;

    public EventBus(boolean async) {
        this.async = async;
        if (async) {
            ThreadFactory factory = new ThreadFactory() {
                public Thread newThread(Runnable r) {
                    Thread thread = new Thread(r, "event-bus-" + THREAD_SEQ.getAndIncrement());
                    thread.setDaemon(true);
                    return thread;
                }
            };
            this.pool = Executors.newFixedThreadPool(4, factory);
        } else {
            this.pool = null;
        }
    }

    public void subscribe(Class<?> type, EventListener listener) {
        if (type == null) {
            throw new IllegalArgumentException("type 不能为空");
        }
        if (listener == null) {
            throw new IllegalArgumentException("listener 不能为空");
        }
        synchronized (registry) {
            List<EventListener> listeners = registry.get(type);
            if (listeners == null) {
                listeners = new CopyOnWriteArrayList<EventListener>();
                registry.put(type, listeners);
            }
            // 同一监听器重复订阅只保留一次
            if (!listeners.contains(listener)) {
                listeners.add(listener);
            }
        }
    }

    public void unsubscribe(Class<?> type, EventListener listener) {
        if (type == null || listener == null) {
            throw new IllegalArgumentException("type/listener 不能为空");
        }
        synchronized (registry) {
            List<EventListener> listeners = registry.get(type);
            if (listeners != null) {
                listeners.remove(listener);
                if (listeners.isEmpty()) {
                    registry.remove(type);
                }
            }
        }
    }

    public void publish(Object event) {
        if (event == null) {
            throw new IllegalArgumentException("event 不能为空");
        }
        // 精确匹配事件类型；无订阅者时直接返回，不报错
        List<EventListener> listeners = registry.get(event.getClass());
        if (listeners == null || listeners.isEmpty()) {
            return;
        }
        final Object publishedEvent = event;
        final List<EventListener> snapshot = new ArrayList<EventListener>(listeners);
        if (async) {
            pool.execute(new Runnable() {
                public void run() {
                    dispatch(publishedEvent, snapshot);
                }
            });
        } else {
            dispatch(publishedEvent, snapshot);
        }
    }

    private void dispatch(Object event, List<EventListener> listeners) {
        for (EventListener listener : listeners) {
            try {
                listener.onEvent(event);
            } catch (RuntimeException e) {
                // 捕获必须包住单个监听器，不能包住整个循环
                String message = "[EventBus] 监听器 " + listener.name()
                        + " 处理事件 " + event.getClass().getSimpleName()
                        + " 异常已隔离: " + e.getClass().getSimpleName()
                        + ": " + e.getMessage();
                logs.add(message);
                System.out.println(message);
            }
        }
    }

    public int listenerCount(Class<?> type) {
        if (type == null) {
            return 0;
        }
        List<EventListener> listeners = registry.get(type);
        return listeners == null ? 0 : listeners.size();
    }

    public void shutdown() {
        if (pool == null) {
            return;
        }
        pool.shutdown();
        try {
            if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
                pool.shutdownNow();
                if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
                    System.out.println("[EventBus] 异步任务在等待 5 秒后仍未结束");
                }
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public List<String> getLogs() {
        return Collections.unmodifiableList(new ArrayList<String>(logs));
    }

    public boolean isAsync() {
        return async;
    }
}
