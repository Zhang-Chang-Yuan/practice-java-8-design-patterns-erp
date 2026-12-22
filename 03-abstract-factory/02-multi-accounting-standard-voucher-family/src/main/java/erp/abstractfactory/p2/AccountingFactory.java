package erp.abstractfactory.p2;

/**
 * 会计准则工厂
 */
public interface AccountingFactory {
    /** TODO: 创建凭证 */
    Voucher createVoucher(String voucherNo);

    /** TODO: 创建科目表 */
    AccountChart createChart();

    /** TODO: 创建资产负债表 */
    BalanceReport createReport();

    /** TODO: 准则名，如 CAS / IFRS */
    String standard();
}
