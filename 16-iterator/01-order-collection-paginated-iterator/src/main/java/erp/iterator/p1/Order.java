package erp.iterator.p1;

import java.math.BigDecimal;

/** 订单（不可变）。 */
public class Order {
    private final String orderNo;
    private final String customer;
    private final BigDecimal amount;

    public Order(String orderNo, String customer, BigDecimal amount) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (customer == null || customer.trim().isEmpty()) {
            throw new IllegalArgumentException("customer 不能为空");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        this.orderNo = orderNo.trim();
        this.customer = customer.trim();
        this.amount = amount;
    }

    public String getOrderNo() { return orderNo; }
    public String getCustomer() { return customer; }
    public BigDecimal getAmount() { return amount; }
}
