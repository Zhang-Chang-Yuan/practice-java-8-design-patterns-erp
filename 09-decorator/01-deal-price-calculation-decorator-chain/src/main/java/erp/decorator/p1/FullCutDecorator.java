package erp.decorator.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 满减装饰器：每满 1000 减 100，最多 3 次，且金额不低于 0。 */
public class FullCutDecorator extends AbstractPriceDecorator {
    private static final BigDecimal THRESHOLD = new BigDecimal("1000");
    private static final BigDecimal CUT = new BigDecimal("100");
    private static final int MAX_TIMES = 3;

    public FullCutDecorator(PriceCalculator delegate) {
        super(delegate);
    }

    public BigDecimal calc(OrderContext ctx) {
        BigDecimal amount = delegate.calc(ctx);
        int times = amount.divideToIntegralValue(THRESHOLD).intValue();
        if (times < 0) {
            times = 0;
        }
        if (times > MAX_TIMES) {
            times = MAX_TIMES;
        }
        BigDecimal result = amount.subtract(CUT.multiply(BigDecimal.valueOf(times)));
        if (result.compareTo(BigDecimal.ZERO) < 0) {
            result = BigDecimal.ZERO;
        }
        return result.setScale(2, RoundingMode.HALF_UP);
    }

    public String describe() {
        return delegate.describe() + " -> 满减";
    }
}
