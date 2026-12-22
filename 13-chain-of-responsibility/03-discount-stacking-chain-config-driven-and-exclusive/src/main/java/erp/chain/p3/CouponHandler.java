package erp.chain.p3;

import java.math.BigDecimal;

/**
 * 优惠券（与品类折扣互斥）
 */
public class CouponHandler extends DiscountHandler {
    private final BigDecimal couponValue;

    public CouponHandler(BigDecimal couponValue) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void doHandle(DiscountContext ctx) {
        // TODO: 若已应用 CATEGORY 则记录跳过并停止，否则减券额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String ruleName() {
        // TODO: 返回 COUPON
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
