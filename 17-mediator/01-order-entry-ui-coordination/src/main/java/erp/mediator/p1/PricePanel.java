package erp.mediator.p1;

import java.math.BigDecimal;

/**
 * 价格模块
 */
public class PricePanel extends Colleague {
    private BigDecimal price = new BigDecimal("100");

    public PricePanel(OrderMediator mediator) {
        super(mediator, "价格面板");
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void applyLevel(String level) {
        // TODO: VIP 打 9 折，STANDARD 原价，然后 changed(PRICE_CHANGED, price)
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getPrice() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
