package erp.chain.p2;

import java.math.BigDecimal;

/** 待校验订单。 */
public class OrderContext {
    private String customer;
    private String item;
    private String warehouse;
    private int qty;
    private BigDecimal amount;
    private BigDecimal creditUsed;
    private BigDecimal creditLimit;

    public OrderContext() {
    }

    public OrderContext(String customer, String item, String warehouse, int qty,
                        BigDecimal amount, BigDecimal creditUsed, BigDecimal creditLimit) {
        this.customer = customer;
        this.item = item;
        this.warehouse = warehouse;
        this.qty = qty;
        this.amount = amount;
        this.creditUsed = creditUsed;
        this.creditLimit = creditLimit;
    }

    public String getCustomer() { return customer; }
    public void setCustomer(String customer) { this.customer = customer; }
    public String getItem() { return item; }
    public void setItem(String item) { this.item = item; }
    public String getWarehouse() { return warehouse; }
    public void setWarehouse(String warehouse) { this.warehouse = warehouse; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public BigDecimal getCreditUsed() { return creditUsed; }
    public void setCreditUsed(BigDecimal creditUsed) { this.creditUsed = creditUsed; }
    public BigDecimal getCreditLimit() { return creditLimit; }
    public void setCreditLimit(BigDecimal creditLimit) { this.creditLimit = creditLimit; }
}
