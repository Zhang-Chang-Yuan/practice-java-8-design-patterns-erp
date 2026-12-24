package erp.strategy.p3;

import java.math.BigDecimal;

/** 运费策略。 */
public interface FreightStrategy {
    BigDecimal calc(FreightContext ctx);

    String code();
}
