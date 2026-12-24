package erp.template.p2;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 销售订单审核。 */
public class SalesOrderAuditFlow extends AbstractAuditFlow {
    protected void preCheck(Document doc) {
        if (doc.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("销售订单金额必须大于 0，实际="
                    + doc.getAmount().toPlainString());
        }
    }

    protected BigDecimal calculate(Document doc) {
        return doc.getAmount().multiply(new BigDecimal("1.13"))
                .setScale(2, RoundingMode.HALF_UP);
    }

    protected void postAccounting(Document doc, BigDecimal amount) {
        System.out.println("[销售订单记账] 借 应收账款 / 贷 主营业务收入，含税金额="
                + amount.toPlainString());
    }
}
