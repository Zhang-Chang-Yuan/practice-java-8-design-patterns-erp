package erp.abstractfactory.p2;

/**
 * IFRS 工厂
 */
public class IfrsAccountingFactory implements AccountingFactory {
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
        // TODO: 返回 IFRS
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
