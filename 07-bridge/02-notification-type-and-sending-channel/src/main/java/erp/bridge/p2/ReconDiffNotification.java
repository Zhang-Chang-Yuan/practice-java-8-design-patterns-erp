package erp.bridge.p2;

import java.math.BigDecimal;

/** 对账差异通知。 */
public class ReconDiffNotification extends Notification {
    private final String supplier;
    private final BigDecimal diff;

    public ReconDiffNotification(String bizNo, String supplier, BigDecimal diff) {
        super(bizNo);
        if (supplier == null || supplier.trim().isEmpty()) {
            throw new IllegalArgumentException("supplier 不能为空");
        }
        if (diff == null) {
            throw new IllegalArgumentException("diff 不能为空");
        }
        this.supplier = supplier.trim();
        this.diff = diff;
    }

    protected String subject() {
        return "对账差异";
    }

    protected String body() {
        return "供应商 " + supplier + " 对账差异金额 " + diff.toPlainString();
    }

    public int priority() {
        return 3;
    }
}
