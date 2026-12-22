package erp.decorator.p1;

import java.math.BigDecimal;

/**
 * 装饰器基类（持有被装饰对象）
 */
public abstract class AbstractPriceDecorator implements PriceCalculator {
    protected final PriceCalculator delegate;

    protected AbstractPriceDecorator(PriceCalculator delegate) {
        // TODO: 拒绝 null，否则链断了不知道
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal calc(OrderContext ctx) {
        // TODO: 默认直接转发，子类按需覆盖
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 默认转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
