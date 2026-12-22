package erp.decorator.p1;

import java.math.BigDecimal;

/**
 * 会员折扣装饰器
 */
public class MemberDiscountDecorator extends AbstractPriceDecorator {
    public MemberDiscountDecorator(PriceCalculator delegate) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal calc(OrderContext ctx) {
        // TODO: 先取 delegate 结果，再按等级打折
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 拼 会员X折
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
