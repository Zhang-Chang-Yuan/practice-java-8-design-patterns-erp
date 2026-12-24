package erp.observer.p1;

import java.math.BigDecimal;

/** 订单状态变更事件。 */
public class OrderEvent {
    private final String orderNo;
    private final String fromStatus;
    private final String toStatus;
    private final BigDecimal amount;

    public OrderEvent(String orderNo, String fromStatus, String toStatus, BigDecimal amount) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (fromStatus == null || toStatus == null) {
            throw new IllegalArgumentException("fromStatus/toStatus 不能为空");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        this.orderNo = orderNo.trim();
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
        this.amount = amount;
    }

    public String getOrderNo() { return orderNo; }
    public String getFromStatus() { return fromStatus; }
    public String getToStatus() { return toStatus; }
    public BigDecimal getAmount() { return amount; }
}
