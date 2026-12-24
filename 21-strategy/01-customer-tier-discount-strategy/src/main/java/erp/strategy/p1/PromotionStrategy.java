package erp.strategy.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 大促叠加（再 95 折）。
 * 它实现 DiscountStrategy，可像普通策略一样交给 PriceEngine；
 * 内部又包装另一个 DiscountStrategy 委托计算，因此本质是“策略组合/装饰手法”，
 * 用于在任意原策略上叠加一层大促算法而不修改原策略类。
 */
public class PromotionStrategy implements DiscountStrategy {
    private static final BigDecimal PROMOTION_RATE = new BigDecimal("0.95");
    private final DiscountStrategy delegate;

    public PromotionStrategy(DiscountStrategy delegate) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate 不能为空");
        }
        this.delegate = delegate;
    }

    public BigDecimal apply(BigDecimal amount) {
        BigDecimal discounted = delegate.apply(amount);
        return discounted.multiply(PROMOTION_RATE).setScale(2, RoundingMode.HALF_UP);
    }

    public String name() {
        return "大促+" + delegate.name();
    }
}
