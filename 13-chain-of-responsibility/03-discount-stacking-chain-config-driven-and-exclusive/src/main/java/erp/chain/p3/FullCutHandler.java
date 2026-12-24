package erp.chain.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 满减：每满 1000 减 100，最多 2 次。 */
public class FullCutHandler extends DiscountHandler {
    private static final BigDecimal THOUSAND = new BigDecimal("1000");
    private static final BigDecimal CUT = new BigDecimal("100");
    private static final int MAX_TIMES = 2;

    protected void doHandle(DiscountContext ctx) {
        if (ctx.hasApplied(ruleName())) {
            return;
        }
        BigDecimal current = ctx.getCurrent();
        int times = current.divideToIntegralValue(THOUSAND).intValue();
        if (times <= 0) {
            return;
        }
        if (times > MAX_TIMES) {
            times = MAX_TIMES;
        }
        BigDecimal nextAmount = current.subtract(CUT.multiply(BigDecimal.valueOf(times)));
        if (nextAmount.compareTo(BigDecimal.ZERO) < 0) {
            nextAmount = BigDecimal.ZERO;
        }
        ctx.apply(ruleName(), nextAmount.setScale(2, RoundingMode.HALF_UP));
    }

    public String ruleName() {
        return "FULL_CUT";
    }
}
