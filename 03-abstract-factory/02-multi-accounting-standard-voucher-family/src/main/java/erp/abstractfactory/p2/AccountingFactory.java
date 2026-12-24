package erp.abstractfactory.p2;

/** 会计准则抽象工厂。 */
public interface AccountingFactory {
    Voucher createVoucher(String voucherNo);

    AccountChart createChart();

    BalanceReport createReport();

    /** 准则名，如 CAS / IFRS。 */
    String standard();
}
