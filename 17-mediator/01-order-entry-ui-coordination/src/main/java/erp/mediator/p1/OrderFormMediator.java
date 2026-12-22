package erp.mediator.p1;

/**
 * 订单表单中介者（集中协调）
 */
public class OrderFormMediator implements OrderMediator {
    private CustomerPanel customer;
    private PricePanel price;
    private StockPanel stock;
    private CreditPanel credit;
    private boolean updating;

    public void bind(CustomerPanel c, PricePanel p, StockPanel s, CreditPanel cr) {
        // TODO: 注入四个同事
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void notify(Colleague sender, String event, Object data) {
        // TODO: 按事件分发；updating 为 true 时直接返回，防止循环
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void changeQty(int qty) {
        // TODO: 模拟用户改数量，先触发库存预占再触发额度检查
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
