package erp.template.p2;

import java.math.BigDecimal;

/**
 * 采购订单审核
 */
public class PurchaseOrderAuditFlow extends AbstractAuditFlow {
    protected void preCheck(Document doc) {
        // TODO: 供应商非空（用 type 模拟）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected BigDecimal calculate(Document doc) {
        // TODO: 数量 <= 0 抛 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void postAccounting(Document doc, BigDecimal amount) {
        // TODO: 借 库存 / 贷 应付账款
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
