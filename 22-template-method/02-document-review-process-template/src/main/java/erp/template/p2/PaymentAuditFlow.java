package erp.template.p2;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 付款单审核。 */
public class PaymentAuditFlow extends AbstractAuditFlow {
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("1000000");

    protected void preCheck(Document doc) {
        if (doc.getAmount().compareTo(BigDecimal.ZERO) <= 0
                || doc.getAmount().compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException("付款金额必须大于 0 且不超过 1000000，实际="
                    + doc.getAmount().toPlainString());
        }
    }

    protected BigDecimal calculate(Document doc) {
        return doc.getAmount().setScale(2, RoundingMode.HALF_UP);
    }

    protected void postAccounting(Document doc, BigDecimal amount) {
        System.out.println("[付款单记账] 借 应付账款 / 贷 银行存款，金额="
                + amount.toPlainString());
    }
}
