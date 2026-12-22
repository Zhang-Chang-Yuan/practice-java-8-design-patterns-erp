package erp.mediator.p1;

import java.math.BigDecimal;

/**
 * 信用额度模块
 */
public class CreditPanel extends Colleague {
    private BigDecimal limit = new BigDecimal("10000");

    public CreditPanel(OrderMediator mediator) {
        super(mediator, "信用面板");
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void check(BigDecimal amount) {
        // TODO: 超额打印警告，否则打印可用额度
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getLimit() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
