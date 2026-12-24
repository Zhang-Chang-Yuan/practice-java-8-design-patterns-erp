package erp.abstractfactory.p2;

/** IFRS 凭证。 */
public class IfrsVoucher extends AbstractVoucher {
    public IfrsVoucher(String voucherNo, AccountChart chart) {
        super(voucherNo, chart);
    }

    protected String title() {
        return "[IFRS Voucher " + voucherNo() + "]";
    }

    protected String debitLabel() {
        return "Dr";
    }

    protected String creditLabel() {
        return "Cr";
    }
}
