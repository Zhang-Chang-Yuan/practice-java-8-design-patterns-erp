package erp.strategy.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 黑卡 90 折。 */
public class BlackStrategy implements DiscountStrategy {
    private static final BigDecimal RATE = new BigDecimal("0.90");

    public BigDecimal apply(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("amount 不能为空且不能为负");
        }
        return amount.multiply(RATE).setScale(2, RoundingMode.HALF_UP);
    }

    public String name() {
        return "黑卡90折";
    }
}
