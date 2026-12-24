package erp.abstractfactory.p2;

/** 中国会计准则工厂：凭证、科目表、报表均属于 CAS 族。 */
public class CasAccountingFactory implements AccountingFactory {
    private final AccountChart chart = new CasAccountChart();

    public Voucher createVoucher(String voucherNo) {
        return new CasVoucher(voucherNo, chart);
    }

    public AccountChart createChart() {
        return chart;
    }

    public BalanceReport createReport() {
        return new CasBalanceReport(chart);
    }

    public String standard() {
        return "CAS";
    }
}
