package erp.template.p2;

import java.math.BigDecimal;

/**
 * 审核流程模板
 */
public abstract class AbstractAuditFlow {
    public final AuditResult audit(Document doc) {
        // TODO: 五步编排 + 每步日志 + 异常捕获
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 校验 */
    protected abstract void preCheck(Document doc);

    /** TODO: 计算金额 */
    protected abstract BigDecimal calculate(Document doc);

    /** TODO: 记账 */
    protected abstract void postAccounting(Document doc, BigDecimal amount);

    protected void beforeAudit(Document doc) {
        // TODO: 钩子：审核前，默认空
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
