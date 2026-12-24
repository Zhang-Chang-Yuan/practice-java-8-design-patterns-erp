package erp.abstractfactory.p2;

/** CAS 凭证。 */
public class CasVoucher extends AbstractVoucher {
    public CasVoucher(String voucherNo, AccountChart chart) {
        super(voucherNo, chart);
    }

    protected String title() {
        return "[CAS 凭证 " + voucherNo() + "]";
    }

    protected String debitLabel() {
        return "借方";
    }

    protected String creditLabel() {
        return "贷方";
    }
}
