package erp.chain.p1;

import java.math.BigDecimal;

/**
 * 审批人（链节点）
 */
public abstract class Approver {
    protected Approver next;
    protected final String role;
    protected final BigDecimal limit;

    protected Approver(String role, BigDecimal limit) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Approver setNext(Approver next) {
        // TODO: 返回 next，方便链式串联
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 处理或转发 */
    public abstract ApprovalResult approve(PurchaseRequest req);

    protected boolean canHandle(BigDecimal amount) {
        // TODO: amount <= limit
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
