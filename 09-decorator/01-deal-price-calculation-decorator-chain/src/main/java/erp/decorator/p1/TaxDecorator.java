package erp.decorator.p1;

import java.math.BigDecimal;

/**
 * 税费装饰器
 */
public class TaxDecorator extends AbstractPriceDecorator {
    public TaxDecorator(PriceCalculator delegate) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal calc(OrderContext ctx) {
        // TODO: 含税价 = 不含税 × 1.13，保留 2 位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 拼 增值税13%
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
