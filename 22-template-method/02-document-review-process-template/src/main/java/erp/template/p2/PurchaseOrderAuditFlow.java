package erp.template.p2;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 采购订单审核。 */
public class PurchaseOrderAuditFlow extends AbstractAuditFlow {
    protected void preCheck(Document doc) {
        if (!"PURCHASE".equalsIgnoreCase(doc.getType())) {
            throw new IllegalArgumentException("采购订单类型非法: " + doc.getType());
        }
    }

    protected BigDecimal calculate(Document doc) {
        if (doc.getQty() <= 0) {
            throw new IllegalArgumentException("采购数量必须大于 0，实际=" + doc.getQty());
        }
        return doc.getAmount().multiply(BigDecimal.valueOf(doc.getQty()))
                .setScale(2, RoundingMode.HALF_UP);
    }

    protected void postAccounting(Document doc, BigDecimal amount) {
        System.out.println("[采购订单记账] 借 库存 / 贷 应付账款，金额="
                + amount.toPlainString());
    }
}
