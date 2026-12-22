package erp.chain.p1;

import java.math.BigDecimal;

/**
 * 采购申请
 */
public class PurchaseRequest {
    private final String reqNo;
    private final BigDecimal amount;
    private final String applicant;

    public PurchaseRequest(String reqNo, BigDecimal amount, String applicant) {
        // TODO: 金额必须 > 0
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getReqNo() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getAmount() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getApplicant() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
