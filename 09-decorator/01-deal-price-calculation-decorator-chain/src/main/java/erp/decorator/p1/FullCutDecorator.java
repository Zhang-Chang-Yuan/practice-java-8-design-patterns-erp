package erp.decorator.p1;

import java.math.BigDecimal;

/**
 * 满减装饰器
 */
public class FullCutDecorator extends AbstractPriceDecorator {
    public FullCutDecorator(PriceCalculator delegate) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal calc(OrderContext ctx) {
        // TODO: 每满 1000 减 100，最多 3 次，不能减成负数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 拼 满减
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
