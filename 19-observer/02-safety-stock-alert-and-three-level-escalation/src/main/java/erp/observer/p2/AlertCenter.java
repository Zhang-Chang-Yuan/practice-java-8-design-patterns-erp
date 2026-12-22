package erp.observer.p2;

import java.util.*;

/**
 * 告警中心
 */
public class AlertCenter {
    private final AlertDispatcher dispatcher;
    private final List<StockAlert> pending = new ArrayList<StockAlert>();

    public AlertCenter(AlertDispatcher dispatcher) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void raise(StockAlert alert) {
        // TODO: 低于安全库存才加入待处理
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void escalate(long nowMillis) {
        // TODO: 遍历待处理告警与观察者，满足 delay 且未通知且 supports 则触发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
