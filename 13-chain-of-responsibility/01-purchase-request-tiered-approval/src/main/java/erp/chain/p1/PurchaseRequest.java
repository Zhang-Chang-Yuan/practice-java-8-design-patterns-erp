package erp.chain.p1;

import java.math.BigDecimal;

/** 采购申请。 */
public class PurchaseRequest {
    private final String reqNo;
    private final BigDecimal amount;
    private final String applicant;

    public PurchaseRequest(String reqNo, BigDecimal amount, String applicant) {
        if (reqNo == null || reqNo.trim().isEmpty()) {
            throw new IllegalArgumentException("reqNo 不能为空");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("采购金额必须大于 0，实际=" + amount);
        }
        if (applicant == null || applicant.trim().isEmpty()) {
            throw new IllegalArgumentException("applicant 不能为空");
        }
        this.reqNo = reqNo.trim();
        this.amount = amount;
        this.applicant = applicant.trim();
    }

    public String getReqNo() { return reqNo; }
    public BigDecimal getAmount() { return amount; }
    public String getApplicant() { return applicant; }
}
