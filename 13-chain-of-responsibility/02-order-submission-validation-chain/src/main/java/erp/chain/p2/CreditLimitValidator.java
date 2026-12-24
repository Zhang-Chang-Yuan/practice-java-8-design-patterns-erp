package erp.chain.p2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** 信用额度校验：已用额度 + 本次金额 <= 信用额度。 */
public class CreditLimitValidator extends AbstractValidator {
    protected void doValidate(OrderContext ctx, List<String> errors) {
        BigDecimal amount = ctx.getAmount();
        BigDecimal used = ctx.getCreditUsed();
        BigDecimal limit = ctx.getCreditLimit();
        if (amount == null || used == null || limit == null) {
            errors.add("信用额度数据不完整: amount/creditUsed/creditLimit 不能为空");
            return;
        }
        BigDecimal total = used.add(amount);
        if (total.compareTo(limit) > 0) {
            BigDecimal excess = total.subtract(limit).setScale(2, RoundingMode.HALF_UP);
            errors.add("信用额度不足: 已用=" + used.toPlainString()
                    + ", 本次=" + amount.toPlainString()
                    + ", 额度=" + limit.toPlainString()
                    + ", 超额=" + excess.toPlainString());
        }
    }
}
