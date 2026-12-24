package erp.iterator.p3;

import java.math.BigDecimal;

/** 订单（不可变）。 */
public class Order {
    private final String orderNo;
    private final String status;
    private final BigDecimal amount;

    public Order(String orderNo, String status, BigDecimal amount) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("status 不能为空");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        this.orderNo = orderNo.trim();
        this.status = status.trim();
        this.amount = amount;
    }

    public String getOrderNo() { return orderNo; }
    public String getStatus() { return status; }
    public BigDecimal getAmount() { return amount; }

    @Override
    public String toString() {
        return orderNo + "(" + status + ", " + amount.toPlainString() + ")";
    }
}
