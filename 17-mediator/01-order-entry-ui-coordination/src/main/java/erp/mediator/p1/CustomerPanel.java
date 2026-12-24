package erp.mediator.p1;

/** 客户模块。 */
public class CustomerPanel extends Colleague {
    private String customer;
    private String priceLevel = "STANDARD";

    public CustomerPanel(OrderMediator mediator) {
        super(mediator, "客户面板");
    }

    public void selectCustomer(String customer, String level) {
        if (customer == null || customer.trim().isEmpty()) {
            throw new IllegalArgumentException("customer 不能为空");
        }
        if (level == null || level.trim().isEmpty()) {
            throw new IllegalArgumentException("level 不能为空");
        }
        this.customer = customer.trim();
        this.priceLevel = level.trim();
        System.out.println("[客户面板] 选择客户=" + this.customer + "，价格等级=" + this.priceLevel);
        changed("CUSTOMER_CHANGED", this.priceLevel);
    }

    public String getPriceLevel() { return priceLevel; }
    public String getCustomer() { return customer; }
}
