package erp.strategy.p1;

import java.math.BigDecimal;

/** 计价引擎（Context）：运行期可切换策略。 */
public class PriceEngine {
    private DiscountStrategy strategy;

    public PriceEngine(DiscountStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(DiscountStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("strategy 不能为空");
        }
        this.strategy = strategy;
    }

    public BigDecimal checkout(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("amount 不能为空且不能为负");
        }
        return strategy.apply(amount);
    }

    public DiscountStrategy getStrategy() {
        return strategy;
    }
}
