package erp.decorator.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 增值税装饰器：含税价 = 不含税价 * 1.13。 */
public class TaxDecorator extends AbstractPriceDecorator {
    private static final BigDecimal TAX_RATE = new BigDecimal("1.13");

    public TaxDecorator(PriceCalculator delegate) {
        super(delegate);
    }

    public BigDecimal calc(OrderContext ctx) {
        return delegate.calc(ctx).multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);
    }

    public String describe() {
        return delegate.describe() + " -> 增值税13%";
    }
}
