package erp.command.p2;

import java.math.BigDecimal;

/** 凭证（不可变）。 */
public class Voucher {
    private final String voucherNo;
    private final String summary;
    private final BigDecimal amount;

    public Voucher(String voucherNo, String summary, BigDecimal amount) {
        if (voucherNo == null || voucherNo.trim().isEmpty()) {
            throw new IllegalArgumentException("voucherNo 不能为空");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        this.voucherNo = voucherNo.trim();
        this.summary = summary == null ? "" : summary.trim();
        this.amount = amount;
    }

    public String getVoucherNo() { return voucherNo; }
    public String getSummary() { return summary; }
    public BigDecimal getAmount() { return amount; }

    @Override
    public String toString() {
        return voucherNo + "(" + summary + ", " + amount.toPlainString() + ")";
    }
}
