package erp.strategy.p3;

import java.math.BigDecimal;

/**
 * 首重 + 续重
 */
public class BasePlusStrategy implements FreightStrategy {
    private final BigDecimal firstFee;
    private final BigDecimal continuedFee;

    public BasePlusStrategy(BigDecimal firstFee, BigDecimal continuedFee) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal calc(FreightContext ctx) {
        // TODO: 首重 1kg 内 firstFee，之后每 0.5kg 加 continuedFee
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String code() {
        // TODO: 返回 BASE_PLUS
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
