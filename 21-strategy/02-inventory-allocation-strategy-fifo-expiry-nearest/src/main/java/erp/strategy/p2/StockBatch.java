package erp.strategy.p2;

import java.time.LocalDate;

/** 库存批次。 */
public class StockBatch {
    private final String item;
    private final String warehouse;
    private final String batchNo;
    private final int qty;
    private final LocalDate inboundDate;
    private final LocalDate expiryDate;
    private final int distanceKm;

    public StockBatch(String item, String warehouse, String batchNo, int qty,
                      LocalDate inboundDate, LocalDate expiryDate, int distanceKm) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (warehouse == null || warehouse.trim().isEmpty()) {
            throw new IllegalArgumentException("warehouse 不能为空");
        }
        if (batchNo == null || batchNo.trim().isEmpty()) {
            throw new IllegalArgumentException("batchNo 不能为空");
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        if (inboundDate == null || expiryDate == null) {
            throw new IllegalArgumentException("inboundDate/expiryDate 不能为空");
        }
        if (distanceKm < 0) {
            throw new IllegalArgumentException("distanceKm 不能为负");
        }
        this.item = item.trim();
        this.warehouse = warehouse.trim();
        this.batchNo = batchNo.trim();
        this.qty = qty;
        this.inboundDate = inboundDate;
        this.expiryDate = expiryDate;
        this.distanceKm = distanceKm;
    }

    public boolean isExpired(LocalDate today) {
        if (today == null) {
            throw new IllegalArgumentException("today 不能为空");
        }
        return expiryDate.isBefore(today);
    }

    public String getItem() { return item; }
    public String getWarehouse() { return warehouse; }
    public String getBatchNo() { return batchNo; }
    public int getQty() { return qty; }
    public LocalDate getInboundDate() { return inboundDate; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public int getDistanceKm() { return distanceKm; }

    @Override
    public String toString() {
        return batchNo + "[item=" + item + ", warehouse=" + warehouse + ", qty=" + qty
                + ", inbound=" + inboundDate + ", expiry=" + expiryDate
                + ", distance=" + distanceKm + "km]";
    }
}
