package erp.decorator.p1;

import java.math.BigDecimal;

/**
 * 基础实现：原价汇总
 */
public class BasePriceCalculator implements PriceCalculator {
    public BigDecimal calc(OrderContext ctx) {
        // TODO: 汇总所有行金额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 返回 原价
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
