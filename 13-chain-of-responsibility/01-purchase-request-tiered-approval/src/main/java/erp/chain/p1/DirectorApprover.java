package erp.chain.p1;

import java.math.BigDecimal;

/**
 * 总监（20 万以内）
 */
public class DirectorApprover extends Approver {
    public DirectorApprover() {
        super("总监", new BigDecimal("200000"));
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public ApprovalResult approve(PurchaseRequest req) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
