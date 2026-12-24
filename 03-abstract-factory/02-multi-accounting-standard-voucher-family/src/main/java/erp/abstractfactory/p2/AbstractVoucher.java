package erp.abstractfactory.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 凭证公共实现：维护分录与借贷平衡计算。 */
abstract class AbstractVoucher implements Voucher {
    private final String voucherNo;
    private final AccountChart chart;
    private final List<VoucherEntry> entries = new ArrayList<VoucherEntry>();

    protected AbstractVoucher(String voucherNo, AccountChart chart) {
        if (voucherNo == null || voucherNo.trim().isEmpty()) {
            throw new IllegalArgumentException("voucherNo 不能为空");
        }
        if (chart == null) {
            throw new IllegalArgumentException("chart 不能为空");
        }
        this.voucherNo = voucherNo.trim();
        this.chart = chart;
    }

    public void addEntry(String account, BigDecimal debit, BigDecimal credit) {
        if (account == null || account.trim().isEmpty()) {
            throw new IllegalArgumentException("account 不能为空");
        }
        if (!chart.exists(account)) {
            throw new IllegalArgumentException("科目不存在: " + account);
        }
        if (debit == null || credit == null) {
            throw new IllegalArgumentException("debit/credit 不能为空");
        }
        if (debit.compareTo(BigDecimal.ZERO) < 0 || credit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("debit/credit 不能为负数");
        }
        entries.add(new VoucherEntry(account, debit, credit));
    }

    public boolean isBalanced() {
        return difference().compareTo(BigDecimal.ZERO) == 0;
    }

    public BigDecimal difference() {
        BigDecimal debitTotal = BigDecimal.ZERO;
        BigDecimal creditTotal = BigDecimal.ZERO;
        for (VoucherEntry entry : entries) {
            debitTotal = debitTotal.add(entry.getDebit());
            creditTotal = creditTotal.add(entry.getCredit());
        }
        return debitTotal.subtract(creditTotal);
    }

    public String voucherNo() {
        return voucherNo;
    }

    public List<VoucherEntry> entries() {
        return Collections.unmodifiableList(entries);
    }

    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append(title()).append('\n');
        for (VoucherEntry entry : entries) {
            sb.append("  ").append(chart.codeOf(entry.getAccountKey())).append(' ')
                    .append(chart.nameOf(entry.getAccountKey()))
                    .append(' ').append(debitLabel()).append('=').append(entry.getDebit().toPlainString())
                    .append(' ').append(creditLabel()).append('=').append(entry.getCredit().toPlainString())
                    .append('\n');
        }
        sb.append("  差额=").append(difference().toPlainString())
                .append(" 平衡=").append(isBalanced());
        return sb.toString();
    }

    protected abstract String title();

    protected abstract String debitLabel();

    protected abstract String creditLabel();
}
