package erp.chain.p1;

import java.math.BigDecimal;

/** 经理（5 万以内）。 */
public class ManagerApprover extends Approver {
    public ManagerApprover() {
        super("经理", new BigDecimal("50000"));
    }
}
