package erp.strategy.p1;

import java.math.BigDecimal;

/**
 * 折扣策略
 */
public interface DiscountStrategy {
    /** TODO: 计算折后价 */
    BigDecimal apply(BigDecimal amount);

    /** TODO: 策略名 */
    String name();
}
