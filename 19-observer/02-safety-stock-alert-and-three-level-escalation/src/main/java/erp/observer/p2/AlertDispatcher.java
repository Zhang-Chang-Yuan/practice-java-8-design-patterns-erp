package erp.observer.p2;

import java.util.*;

/**
 * 分发器（维护观察者列表）
 */
public class AlertDispatcher {
    private final List<StockObserver> observers = new ArrayList<StockObserver>();

    public void register(StockObserver o) {
        // TODO: 注册后按 priority 排序
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void unregister(String channel) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<StockObserver> ordered() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
