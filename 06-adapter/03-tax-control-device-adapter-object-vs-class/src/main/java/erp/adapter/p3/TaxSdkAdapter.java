package erp.adapter.p3;

/**
 * 对象适配器
 */
public class TaxSdkAdapter implements InvoiceDevice {
    private final TaxSdk sdk = new TaxSdk();

    public String print(InvoiceData data) {
        // TODO: 转 JSON，false 抛 IllegalStateException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void cancel(String invoiceNo, String reason) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int remain() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
