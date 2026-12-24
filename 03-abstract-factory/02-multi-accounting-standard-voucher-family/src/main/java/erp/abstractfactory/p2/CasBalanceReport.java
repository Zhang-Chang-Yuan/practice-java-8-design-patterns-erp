package erp.abstractfactory.p2;

/** CAS 资产负债表。 */
public class CasBalanceReport extends AbstractBalanceReport {
    public CasBalanceReport(AccountChart chart) {
        super(chart);
    }

    protected String title() {
        return "[CAS 资产负债表]";
    }

    protected String debitLabel() {
        return "借方";
    }

    protected String creditLabel() {
        return "贷方";
    }
}
