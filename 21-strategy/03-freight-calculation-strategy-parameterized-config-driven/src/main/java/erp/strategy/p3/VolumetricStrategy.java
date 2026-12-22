package erp.strategy.p3;

import java.math.BigDecimal;

/**
 * 体积重计费
 */
public class VolumetricStrategy implements FreightStrategy {
    private final BigDecimal perKg;

    public VolumetricStrategy(BigDecimal perKg) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal calc(FreightContext ctx) {
        // TODO: max(实重, 体积重) × perKg，向上取整
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String code() {
        // TODO: 返回 VOLUMETRIC
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
