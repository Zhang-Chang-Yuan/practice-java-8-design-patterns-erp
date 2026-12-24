package erp.strategy.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 普通客户不参与折扣。 */
public class NoDiscountStrategy implements DiscountStrategy {
    public BigDecimal apply(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("amount 不能为空且不能为负");
        }
        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    public String name() {
        return "普通客户无折扣";
    }
}
