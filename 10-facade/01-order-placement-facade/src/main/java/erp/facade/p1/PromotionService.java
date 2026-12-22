package erp.facade.p1;

import java.math.BigDecimal;

/**
 * 促销中心（子系统）
 */
public class PromotionService {
    public BigDecimal discount(BigDecimal amount, String couponCode) {
        // TODO: 券码无效抛 IllegalArgumentException；有效则按规则减
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
