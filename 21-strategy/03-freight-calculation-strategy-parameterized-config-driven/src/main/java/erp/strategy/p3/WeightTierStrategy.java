package erp.strategy.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 重量阶梯：首 kg 固定价，超出部分每 kg（向上取整）加价。 */
public class WeightTierStrategy implements FreightStrategy {
    private final BigDecimal baseFee;
    private final BigDecimal perKg;

    public WeightTierStrategy(BigDecimal baseFee, BigDecimal perKg) {
        if (baseFee == null || perKg == null
                || baseFee.compareTo(BigDecimal.ZERO) < 0
                || perKg.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("baseFee/perKg 不能为空且不能为负");
        }
        this.baseFee = baseFee;
        this.perKg = perKg;
    }

    public BigDecimal calc(FreightContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        BigDecimal weight = ctx.getWeightKg();
        if (weight.compareTo(BigDecimal.ONE) <= 0) {
            return baseFee.setScale(2, RoundingMode.HALF_UP);
        }
        BigDecimal chargedKg = weight.setScale(0, RoundingMode.UP);
        BigDecimal extraKg = chargedKg.subtract(BigDecimal.ONE);
        return baseFee.add(extraKg.multiply(perKg)).setScale(2, RoundingMode.HALF_UP);
    }

    public String code() {
        return "WEIGHT_TIER";
    }
}
