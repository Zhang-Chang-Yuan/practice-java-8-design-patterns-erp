package erp.abstractfactory.p2;

/** IFRS 资产负债表。 */
public class IfrsBalanceReport extends AbstractBalanceReport {
    public IfrsBalanceReport(AccountChart chart) {
        super(chart);
    }

    protected String title() {
        return "[IFRS Balance Sheet]";
    }

    protected String debitLabel() {
        return "Dr";
    }

    protected String creditLabel() {
        return "Cr";
    }
}
