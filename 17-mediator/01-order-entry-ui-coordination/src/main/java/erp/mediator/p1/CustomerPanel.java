package erp.mediator.p1;

/**
 * 客户模块
 */
public class CustomerPanel extends Colleague {
    private String customer;
    private String priceLevel = "STANDARD";

    public CustomerPanel(OrderMediator mediator) {
        super(mediator, "客户面板");
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void selectCustomer(String customer, String level) {
        // TODO: 设置字段后 changed(CUSTOMER_CHANGED, ...)
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getPriceLevel() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getCustomer() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
