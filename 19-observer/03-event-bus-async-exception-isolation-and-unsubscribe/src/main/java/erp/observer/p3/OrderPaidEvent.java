package erp.observer.p3;

import java.math.BigDecimal;

/** 订单支付成功事件。 */
public class OrderPaidEvent {
    private final String orderNo;
    private final BigDecimal amount;
    private final String customer;

    public OrderPaidEvent(String orderNo, BigDecimal amount, String customer) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        if (customer == null || customer.trim().isEmpty()) {
            throw new IllegalArgumentException("customer 不能为空");
        }
        this.orderNo = orderNo.trim();
        this.amount = amount;
        this.customer = customer.trim();
    }

    public String getOrderNo() { return orderNo; }
    public BigDecimal getAmount() { return amount; }
    public String getCustomer() { return customer; }

    @Override
    public String toString() {
        return "OrderPaidEvent{orderNo='" + orderNo + "', amount=" + amount.toPlainString()
                + ", customer='" + customer + "'}";
    }
}
