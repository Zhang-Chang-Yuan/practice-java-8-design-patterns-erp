package erp.observer.p2;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** 库存告警（记录已通知通道，保证同一通道只发一次）。 */
public class StockAlert {
    private final String item;
    private final String warehouse;
    private final int available;
    private final int safetyStock;
    private final long createdAt;
    private final Set<String> notifiedChannels = new LinkedHashSet<String>();

    public StockAlert(String item, String warehouse, int available,
                      int safetyStock, long createdAt) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (warehouse == null || warehouse.trim().isEmpty()) {
            throw new IllegalArgumentException("warehouse 不能为空");
        }
        if (available < 0) {
            throw new IllegalArgumentException("available 不能为负");
        }
        if (safetyStock < 0) {
            throw new IllegalArgumentException("safetyStock 不能为负");
        }
        this.item = item.trim();
        this.warehouse = warehouse.trim();
        this.available = available;
        this.safetyStock = safetyStock;
        this.createdAt = createdAt;
    }

    public boolean isBelowSafety() {
        return available < safetyStock;
    }

    public void markNotified(String channel) {
        if (channel == null || channel.trim().isEmpty()) {
            throw new IllegalArgumentException("channel 不能为空");
        }
        notifiedChannels.add(channel.trim());
    }

    public boolean isNotified(String channel) {
        return channel != null && notifiedChannels.contains(channel.trim());
    }

    public String getItem() { return item; }
    public String getWarehouse() { return warehouse; }
    public int getAvailable() { return available; }
    public int getSafetyStock() { return safetyStock; }
    public long getCreatedAt() { return createdAt; }

    public int getGap() {
        return safetyStock - available;
    }

    public Set<String> getNotifiedChannels() {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(notifiedChannels));
    }
}
