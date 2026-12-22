package erp.strategy.p3;

import java.math.BigDecimal;

/**
 * 运费策略
 */
public interface FreightStrategy {
    /** TODO: 计算运费 */
    BigDecimal calc(FreightContext ctx);

    /** TODO: 策略编码 */
    String code();
}
