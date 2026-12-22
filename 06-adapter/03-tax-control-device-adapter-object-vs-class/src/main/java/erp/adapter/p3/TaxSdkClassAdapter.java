package erp.adapter.p3;

/**
 * 类适配器（extends TaxSdk）
 */
public class TaxSdkClassAdapter extends TaxSdk implements InvoiceDevice {
    public String print(InvoiceData data) {
        // TODO: 直接调父类 doPrint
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
