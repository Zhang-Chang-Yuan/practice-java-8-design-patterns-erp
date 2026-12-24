package erp.facade.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 促销中心（子系统）：优惠算法属于本子系统，门面不重复实现。 */
public class PromotionService {
    public BigDecimal discount(BigDecimal amount, String couponCode) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("金额非法: " + amount);
        }
        if (couponCode == null || couponCode.trim().isEmpty()) {
            return amount.setScale(2, RoundingMode.HALF_UP);
        }
        String code = couponCode.trim();
        if ("SAVE50".equals(code)) {
            BigDecimal result = amount.subtract(new BigDecimal("50.00"));
            return result.compareTo(BigDecimal.ZERO) < 0
                    ? new BigDecimal("0.00") : result.setScale(2, RoundingMode.HALF_UP);
        }
        if ("DISCOUNT10".equals(code)) {
            return amount.multiply(new BigDecimal("0.90")).setScale(2, RoundingMode.HALF_UP);
        }
        throw new IllegalArgumentException("无效优惠券: " + couponCode);
    }
}
