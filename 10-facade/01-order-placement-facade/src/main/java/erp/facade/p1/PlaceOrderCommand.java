package erp.facade.p1;

/** 下单命令。 */
public class PlaceOrderCommand {
    private String customer;
    private String itemCode;
    private String warehouse;
    private int qty;
    private String couponCode;

    public PlaceOrderCommand() {
    }

    public PlaceOrderCommand(String customer, String itemCode, String warehouse, int qty, String couponCode) {
        this.customer = customer;
        this.itemCode = itemCode;
        this.warehouse = warehouse;
        this.qty = qty;
        this.couponCode = couponCode;
    }

    public String getItemCode() { return itemCode; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }
    public String getWarehouse() { return warehouse; }
    public void setWarehouse(String warehouse) { this.warehouse = warehouse; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public String getCouponCode() { return couponCode; }
    public void setCouponCode(String couponCode) { this.couponCode = couponCode; }
    public String getCustomer() { return customer; }
    public void setCustomer(String customer) { this.customer = customer; }
}
