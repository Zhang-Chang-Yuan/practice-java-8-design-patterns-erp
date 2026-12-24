package erp.chain.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 优惠券：减固定金额；与 CATEGORY 互斥，发现已应用品类折扣则跳过并终止链。 */
public class CouponHandler extends DiscountHandler {
    private final BigDecimal couponValue;

    public CouponHandler(BigDecimal couponValue) {
        if (couponValue == null || couponValue.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("couponValue 必须大于 0");
        }
        this.couponValue = couponValue;
    }

    protected void doHandle(DiscountContext ctx) {
        if (ctx.hasApplied(ruleName())) {
            return;
        }
        if (ctx.hasApplied("CATEGORY")) {
            ctx.recordSkip(ruleName(), "与CATEGORY互斥");
            ctx.stop();
            return;
        }
        BigDecimal nextAmount = ctx.getCurrent().subtract(couponValue);
        if (nextAmount.compareTo(BigDecimal.ZERO) < 0) {
            nextAmount = BigDecimal.ZERO;
        }
        ctx.apply(ruleName(), nextAmount.setScale(2, RoundingMode.HALF_UP));
    }

    public String ruleName() {
        return "COUPON";
    }
}
