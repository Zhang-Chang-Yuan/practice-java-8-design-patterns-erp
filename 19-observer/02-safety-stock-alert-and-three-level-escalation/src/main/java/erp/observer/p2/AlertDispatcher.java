package erp.observer.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** 分发器：维护观察者，按 priority 升序触发满足延迟/支持条件且未通知的通道。 */
public class AlertDispatcher {
    private final List<StockObserver> observers = new ArrayList<StockObserver>();

    public void register(StockObserver o) {
        if (o == null) {
            throw new IllegalArgumentException("observer 不能为空");
        }
        // 同一通道只保留最新注册的观察者
        for (int i = observers.size() - 1; i >= 0; i--) {
            if (observers.get(i).channel().equals(o.channel())) {
                observers.remove(i);
            }
        }
        observers.add(o);
        Collections.sort(observers, new Comparator<StockObserver>() {
            public int compare(StockObserver left, StockObserver right) {
                int byPriority = Integer.compare(left.priority(), right.priority());
                if (byPriority != 0) {
                    return byPriority;
                }
                return left.channel().compareTo(right.channel());
            }
        });
    }

    public void unregister(String channel) {
        if (channel == null || channel.trim().isEmpty()) {
            throw new IllegalArgumentException("channel 不能为空");
        }
        String target = channel.trim();
        for (int i = observers.size() - 1; i >= 0; i--) {
            if (observers.get(i).channel().equals(target)) {
                observers.remove(i);
            }
        }
    }

    public List<StockObserver> ordered() {
        return Collections.unmodifiableList(new ArrayList<StockObserver>(observers));
    }

    /**
     * 按优先级依次判断：未通知 + 已到 delay + supports 才发送。
     * 返回本轮实际触发的通道列表。
     */
    public List<String> dispatch(StockAlert alert, long nowMillis) {
        if (alert == null) {
            throw new IllegalArgumentException("alert 不能为空");
        }
        List<String> triggered = new ArrayList<String>();
        List<StockObserver> snapshot = new ArrayList<StockObserver>(observers);
        for (StockObserver observer : snapshot) {
            if (alert.isNotified(observer.channel())) {
                continue;
            }
            if (nowMillis - alert.getCreatedAt() < observer.delayMillis()) {
                continue;
            }
            if (!observer.supports(alert)) {
                continue;
            }
            try {
                observer.onLowStock(alert);
                // 双保险：即使观察者遗漏，也不会在同一通道重复发送
                alert.markNotified(observer.channel());
                triggered.add(observer.channel());
            } catch (RuntimeException e) {
                System.out.println("[分发器] 通道 " + observer.channel()
                        + " 异常已隔离: " + e.getMessage());
            }
        }
        return triggered;
    }
}
