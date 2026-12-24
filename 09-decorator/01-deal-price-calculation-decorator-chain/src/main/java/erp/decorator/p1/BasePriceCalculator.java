package erp.decorator.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 基础实现：按订单行汇总原价。 */
public class BasePriceCalculator implements PriceCalculator {
    public BigDecimal calc(OrderContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("OrderContext 不能为空");
        }
        BigDecimal total = BigDecimal.ZERO;
        for (OrderLine line : ctx.getLines()) {
            total = total.add(line.amount());
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public String describe() {
        return "原价";
    }
}
