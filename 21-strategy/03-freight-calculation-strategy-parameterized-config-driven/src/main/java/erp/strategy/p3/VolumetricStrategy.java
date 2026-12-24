package erp.strategy.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 体积重计费：max(实重, 体积重) 向上取整后乘单价。 */
public class VolumetricStrategy implements FreightStrategy {
    private final BigDecimal perKg;

    public VolumetricStrategy(BigDecimal perKg) {
        if (perKg == null || perKg.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("perKg 不能为空且不能为负");
        }
        this.perKg = perKg;
    }

    public BigDecimal calc(FreightContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        BigDecimal actual = ctx.getWeightKg();
        BigDecimal volumetric = ctx.volumetricWeight();
        BigDecimal chargeable = actual.max(volumetric).setScale(0, RoundingMode.UP);
        return chargeable.multiply(perKg).setScale(2, RoundingMode.HALF_UP);
    }

    public String code() {
        return "VOLUMETRIC";
    }
}
