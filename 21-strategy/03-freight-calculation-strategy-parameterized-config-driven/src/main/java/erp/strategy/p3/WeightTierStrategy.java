package erp.strategy.p3;

import java.math.BigDecimal;

/**
 * 重量阶梯
 */
public class WeightTierStrategy implements FreightStrategy {
    private final BigDecimal baseFee;
    private final BigDecimal perKg;

    public WeightTierStrategy(BigDecimal baseFee, BigDecimal perKg) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal calc(FreightContext ctx) {
        // TODO: 首 kg 用 baseFee，超出部分按每 kg 向上取整 × perKg
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String code() {
        // TODO: 返回 WEIGHT_TIER
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
