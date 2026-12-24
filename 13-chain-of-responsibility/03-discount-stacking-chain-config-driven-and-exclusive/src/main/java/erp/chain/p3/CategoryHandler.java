package erp.chain.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 品类折扣：家电类 9 折（品类从 DiscountContext 取）。 */
public class CategoryHandler extends DiscountHandler {
    protected void doHandle(DiscountContext ctx) {
        if (ctx.hasApplied(ruleName())) {
            return;
        }
        if (!"家电".equals(ctx.getCategory())) {
            return;
        }
        BigDecimal nextAmount = ctx.getCurrent().multiply(new BigDecimal("0.90"))
                .setScale(2, RoundingMode.HALF_UP);
        ctx.apply(ruleName(), nextAmount);
    }

    public String ruleName() {
        return "CATEGORY";
    }
}
