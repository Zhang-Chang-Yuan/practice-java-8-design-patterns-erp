package erp.mediator.p1;

/** 库存模块。 */
public class StockPanel extends Colleague {
    private final int stock = 50;
    private int reserved;

    public StockPanel(OrderMediator mediator) {
        super(mediator, "库存面板");
    }

    public void reserve(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0，实际=" + qty);
        }
        int available = available();
        if (qty > available) {
            System.out.println("[库存面板] 库存不足: 需要=" + qty + "，可用=" + available);
            return;
        }
        reserved += qty;
        System.out.println("[库存面板] 预占 " + qty + "，累计预占=" + reserved
                + "，可用=" + available());
        changed("STOCK_CHANGED", Integer.valueOf(reserved));
    }

    public int available() {
        return stock - reserved;
    }

    public int getReserved() { return reserved; }
}
