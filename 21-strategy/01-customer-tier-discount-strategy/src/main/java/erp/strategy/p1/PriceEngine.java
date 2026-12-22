package erp.strategy.p1;

import java.math.BigDecimal;

/**
 * 计价引擎（Context）
 */
public class PriceEngine {
    private DiscountStrategy strategy;

    public PriceEngine(DiscountStrategy strategy) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setStrategy(DiscountStrategy strategy) {
        // TODO: 拒绝 null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal checkout(BigDecimal amount) {
        // TODO: 委托策略
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
