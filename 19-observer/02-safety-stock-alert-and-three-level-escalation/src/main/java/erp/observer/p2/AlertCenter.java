package erp.observer.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 告警中心：维护待处理告警，并按模拟时间推进升级。 */
public class AlertCenter {
    private final AlertDispatcher dispatcher;
    private final List<StockAlert> pending = new ArrayList<StockAlert>();
    private final List<String> lastTriggeredChannels = new ArrayList<String>();

    public AlertCenter(AlertDispatcher dispatcher) {
        if (dispatcher == null) {
            throw new IllegalArgumentException("dispatcher 不能为空");
        }
        this.dispatcher = dispatcher;
    }

    public void raise(StockAlert alert) {
        if (alert == null) {
            throw new IllegalArgumentException("alert 不能为空");
        }
        if (alert.isBelowSafety()) {
            pending.add(alert);
            System.out.println("[告警中心] 新增待处理告警: " + alert.getItem()
                    + "@" + alert.getWarehouse());
        }
    }

    public void escalate(long nowMillis) {
        lastTriggeredChannels.clear();
        List<StockAlert> snapshot = new ArrayList<StockAlert>(pending);
        for (StockAlert alert : snapshot) {
            List<String> channels = dispatcher.dispatch(alert, nowMillis);
            for (String channel : channels) {
                lastTriggeredChannels.add(alert.getItem() + "@"
                        + alert.getWarehouse() + ":" + channel);
            }
        }
    }

    public int pendingCount() {
        return pending.size();
    }

    public List<String> getLastTriggeredChannels() {
        return Collections.unmodifiableList(new ArrayList<String>(lastTriggeredChannels));
    }
}
