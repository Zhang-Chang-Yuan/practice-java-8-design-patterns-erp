package erp.strategy.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 运费计算器（Context）：先判包邮，再委托承运商策略并统一保留 2 位。 */
public class FreightCalculator {
    private final FreightStrategyRegistry registry;
    private static final BigDecimal FREE_LIMIT = new BigDecimal("99");

    public FreightCalculator(FreightStrategyRegistry registry) {
        if (registry == null) {
            throw new IllegalArgumentException("registry 不能为空");
        }
        this.registry = registry;
    }

    public BigDecimal shippingFee(String carrier, FreightContext ctx) {
        if (carrier == null || carrier.trim().isEmpty()) {
            throw new IllegalArgumentException("carrier 不能为空");
        }
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        if (isFree(ctx)) {
            return new BigDecimal("0.00");
        }
        FreightStrategy strategy = registry.of(carrier.trim());
        BigDecimal fee = strategy.calc(ctx);
        if (fee == null || fee.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalStateException("策略 " + strategy.code()
                    + " 返回了非法运费: " + fee);
        }
        return fee.setScale(2, RoundingMode.HALF_UP);
    }

    public boolean isFree(FreightContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        return ctx.isVip() || ctx.getOrderAmount().compareTo(FREE_LIMIT) >= 0;
    }
}
