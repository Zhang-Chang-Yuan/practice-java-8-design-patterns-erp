package erp.template.p2;

import java.math.BigDecimal;

/**
 * 销售订单审核
 */
public class SalesOrderAuditFlow extends AbstractAuditFlow {
    protected void preCheck(Document doc) {
        // TODO: 金额必须 > 0
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected BigDecimal calculate(Document doc) {
        // TODO: 含税价 = 金额 × 1.13
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void postAccounting(Document doc, BigDecimal amount) {
        // TODO: 借 应收账款 / 贷 主营业务收入
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
