package erp.abstractfactory.p2;

/** IFRS 工厂：凭证、科目表、报表均属于 IFRS 族。 */
public class IfrsAccountingFactory implements AccountingFactory {
    private final AccountChart chart = new IfrsAccountChart();

    public Voucher createVoucher(String voucherNo) {
        return new IfrsVoucher(voucherNo, chart);
    }

    public AccountChart createChart() {
        return chart;
    }

    public BalanceReport createReport() {
        return new IfrsBalanceReport(chart);
    }

    public String standard() {
        return "IFRS";
    }
}
