package erp.strategy.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 首重 + 续重：1kg 内 firstFee，之后每 0.5kg 加 continuedFee（向上取整）。 */
public class BasePlusStrategy implements FreightStrategy {
    private static final BigDecimal HALF_KG = new BigDecimal("0.5");

    private final BigDecimal firstFee;
    private final BigDecimal continuedFee;

    public BasePlusStrategy(BigDecimal firstFee, BigDecimal continuedFee) {
        if (firstFee == null || continuedFee == null
                || firstFee.compareTo(BigDecimal.ZERO) < 0
                || continuedFee.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("firstFee/continuedFee 不能为空且不能为负");
        }
        this.firstFee = firstFee;
        this.continuedFee = continuedFee;
    }

    public BigDecimal calc(FreightContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        BigDecimal weight = ctx.getWeightKg();
        if (weight.compareTo(BigDecimal.ONE) <= 0) {
            return firstFee.setScale(2, RoundingMode.HALF_UP);
        }
        BigDecimal excess = weight.subtract(BigDecimal.ONE);
        BigDecimal steps = excess.divide(HALF_KG, 0, RoundingMode.UP);
        return firstFee.add(steps.multiply(continuedFee)).setScale(2, RoundingMode.HALF_UP);
    }

    public String code() {
        return "BASE_PLUS";
    }
}
