package erp.chain.p1;

import java.math.BigDecimal;

/**
 * 主管（5000 以内）
 */
public class SupervisorApprover extends Approver {
    public SupervisorApprover() {
        super("主管", new BigDecimal("5000"));
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public ApprovalResult approve(PurchaseRequest req) {
        // TODO: 能处理就通过，否则转发给 next
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
