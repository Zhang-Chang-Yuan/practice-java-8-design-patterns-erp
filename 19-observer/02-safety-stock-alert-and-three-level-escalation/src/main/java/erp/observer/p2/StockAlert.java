package erp.observer.p2;

import java.util.*;

/**
 * 库存告警
 */
public class StockAlert {
    private final String item;
    private final String warehouse;
    private final int available;
    private final int safetyStock;
    private final long createdAt;
    private final Set<String> notifiedChannels = new HashSet<String>();

    public StockAlert(String item, String warehouse, int available, int safetyStock, long createdAt) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isBelowSafety() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void markNotified(String channel) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isNotified(String channel) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getItem() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public long getCreatedAt() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int getGap() {
        // TODO: safetyStock - available
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
