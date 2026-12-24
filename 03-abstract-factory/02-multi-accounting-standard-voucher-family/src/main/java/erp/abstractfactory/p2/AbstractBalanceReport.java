package erp.abstractfactory.p2;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 资产负债表公共实现：按科目汇总所有凭证分录。 */
abstract class AbstractBalanceReport implements BalanceReport {
    private final AccountChart chart;

    protected AbstractBalanceReport(AccountChart chart) {
        if (chart == null) {
            throw new IllegalArgumentException("chart 不能为空");
        }
        this.chart = chart;
    }

    public String render(List<Voucher> vouchers) {
        if (vouchers == null) {
            throw new IllegalArgumentException("vouchers 不能为空");
        }
        Map<String, BigDecimal[]> totals = new LinkedHashMap<String, BigDecimal[]>();
        for (Voucher voucher : vouchers) {
            if (voucher == null) {
                throw new IllegalArgumentException("凭证不能为空");
            }
            for (VoucherEntry entry : voucher.entries()) {
                BigDecimal[] sums = totals.get(entry.getAccountKey());
                if (sums == null) {
                    sums = new BigDecimal[]{BigDecimal.ZERO, BigDecimal.ZERO};
                    totals.put(entry.getAccountKey(), sums);
                }
                sums[0] = sums[0].add(entry.getDebit());
                sums[1] = sums[1].add(entry.getCredit());
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(title()).append('\n');
        BigDecimal totalDebit = BigDecimal.ZERO;
        BigDecimal totalCredit = BigDecimal.ZERO;
        for (Map.Entry<String, BigDecimal[]> item : totals.entrySet()) {
            BigDecimal debit = item.getValue()[0];
            BigDecimal credit = item.getValue()[1];
            totalDebit = totalDebit.add(debit);
            totalCredit = totalCredit.add(credit);
            sb.append("  ").append(chart.codeOf(item.getKey())).append(' ')
                    .append(chart.nameOf(item.getKey()))
                    .append(' ').append(debitLabel()).append('=').append(debit.toPlainString())
                    .append(' ').append(creditLabel()).append('=').append(credit.toPlainString())
                    .append(" 余额=").append(debit.subtract(credit).toPlainString())
                    .append('\n');
        }
        sb.append("  合计 ").append(debitLabel()).append('=').append(totalDebit.toPlainString())
                .append(' ').append(creditLabel()).append('=').append(totalCredit.toPlainString())
                .append(" 平衡=").append(totalDebit.compareTo(totalCredit) == 0);
        return sb.toString();
    }

    protected abstract String title();

    protected abstract String debitLabel();

    protected abstract String creditLabel();
}
