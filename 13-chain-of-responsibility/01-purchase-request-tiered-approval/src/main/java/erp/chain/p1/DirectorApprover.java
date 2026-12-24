package erp.chain.p1;

import java.math.BigDecimal;

/** 总监（20 万以内）。 */
public class DirectorApprover extends Approver {
    public DirectorApprover() {
        super("总监", new BigDecimal("200000"));
    }
}
