package erp.decorator.p1;

import java.math.BigDecimal;

/** 装饰器基类：持有被装饰的计算器。 */
public abstract class AbstractPriceDecorator implements PriceCalculator {
    protected final PriceCalculator delegate;

    protected AbstractPriceDecorator(PriceCalculator delegate) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate 不能为空");
        }
        this.delegate = delegate;
    }

    public BigDecimal calc(OrderContext ctx) {
        return delegate.calc(ctx);
    }

    public String describe() {
        return delegate.describe();
    }
}
