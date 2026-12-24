package erp.strategy.p1;

import java.math.BigDecimal;

/** 折扣策略。 */
public interface DiscountStrategy {
    BigDecimal apply(BigDecimal amount);

    String name();
}
