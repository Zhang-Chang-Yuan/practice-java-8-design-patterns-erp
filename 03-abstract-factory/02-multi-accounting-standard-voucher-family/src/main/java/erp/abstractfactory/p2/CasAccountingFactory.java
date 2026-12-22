package erp.abstractfactory.p2;

/**
 * 中国会计准则工厂
 */
public class CasAccountingFactory implements AccountingFactory {
    public Voucher createVoucher(String voucherNo) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public AccountChart createChart() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BalanceReport createReport() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String standard() {
        // TODO: 返回 CAS
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
