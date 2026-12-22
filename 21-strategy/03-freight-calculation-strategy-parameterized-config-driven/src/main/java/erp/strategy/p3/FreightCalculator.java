package erp.strategy.p3;

import java.math.BigDecimal;

/**
 * 运费计算器（Context）
 */
public class FreightCalculator {
    private final FreightStrategyRegistry registry;
    private static final BigDecimal FREE_LIMIT = new BigDecimal("99");

    public FreightCalculator(FreightStrategyRegistry registry) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal shippingFee(String carrier, FreightContext ctx) {
        // TODO: VIP 或满额返回 0，否则委托策略并保留 2 位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isFree(FreightContext ctx) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
