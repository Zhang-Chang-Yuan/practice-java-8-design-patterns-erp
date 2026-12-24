package erp.mediator.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 信用额度模块。 */
public class CreditPanel extends Colleague {
    private final BigDecimal limit = new BigDecimal("10000.00");
    private BigDecimal lastCheckedAmount;
    private int checkCount;

    public CreditPanel(OrderMediator mediator) {
        super(mediator, "信用面板");
    }

    public void check(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("检查金额不能为空且不能为负");
        }
        lastCheckedAmount = amount;
        checkCount++;
        if (amount.compareTo(limit) > 0) {
            BigDecimal excess = amount.subtract(limit).setScale(2, RoundingMode.HALF_UP);
            System.out.println("[信用面板] 超额警告: 需要=" + amount.toPlainString()
                    + "，额度=" + limit.toPlainString() + "，超额=" + excess.toPlainString());
        } else {
            BigDecimal remaining = limit.subtract(amount).setScale(2, RoundingMode.HALF_UP);
            System.out.println("[信用面板] 额度检查通过: 需要=" + amount.toPlainString()
                    + "，可用额度=" + remaining.toPlainString());
        }
    }

    public BigDecimal getLimit() { return limit; }
    public BigDecimal getLastCheckedAmount() { return lastCheckedAmount; }
    public int getCheckCount() { return checkCount; }
}
