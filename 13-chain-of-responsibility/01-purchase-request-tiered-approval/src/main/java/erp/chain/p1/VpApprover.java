package erp.chain.p1;

import java.math.BigDecimal;

/** 副总：新增审批级别只需新增本类并在链尾 setNext，不修改已有审批人。 */
public class VpApprover extends Approver {
    public VpApprover() {
        super("副总", new BigDecimal("1000000"));
    }
}
