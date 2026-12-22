package erp.mediator.p1;

/**
 * 库存模块
 */
public class StockPanel extends Colleague {
    private int stock = 50;
    private int reserved;

    public StockPanel(OrderMediator mediator) {
        super(mediator, "库存面板");
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void reserve(int qty) {
        // TODO: 不足打印提示，足够则 reserved+=qty 并 changed(STOCK_CHANGED, reserved)
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int available() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
