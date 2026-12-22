package erp.template.p2;

import java.math.BigDecimal;

/**
 * 付款单审核
 */
public class PaymentAuditFlow extends AbstractAuditFlow {
    protected void preCheck(Document doc) {
        // TODO: 金额必须 > 0 且不超过 100 万
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected BigDecimal calculate(Document doc) {
        // TODO: 直接返回金额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void postAccounting(Document doc, BigDecimal amount) {
        // TODO: 借 应付账款 / 贷 银行存款
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
