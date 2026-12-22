package erp.strategy.p1;

import java.math.BigDecimal;

/**
 * 大促叠加（再 95 折）
 */
public class PromotionStrategy implements DiscountStrategy {
    private final DiscountStrategy delegate;

    public PromotionStrategy(DiscountStrategy delegate) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal apply(BigDecimal amount) {
        // TODO: 先 delegate 再 ×0.95
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 拼 大促+delegate.name()
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
