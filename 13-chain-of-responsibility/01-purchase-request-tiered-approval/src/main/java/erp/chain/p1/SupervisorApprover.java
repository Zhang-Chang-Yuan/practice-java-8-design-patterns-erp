package erp.chain.p1;

import java.math.BigDecimal;

/** 主管（5000 以内）。 */
public class SupervisorApprover extends Approver {
    public SupervisorApprover() {
        super("主管", new BigDecimal("5000"));
    }
}
