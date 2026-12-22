package erp.strategy.p1;

import java.math.BigDecimal;

/**
 * 银卡 98 折
 */
public class SilverStrategy implements DiscountStrategy {
    public BigDecimal apply(BigDecimal amount) {
        // TODO: ×0.98，保留 2 位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 返回 银卡98折
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
