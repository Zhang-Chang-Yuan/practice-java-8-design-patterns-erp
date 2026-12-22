package erp.adapter.p3;

/**
 * 反向适配：把新设备接给老系统
 */
public class OldSystemAdapter extends LegacyPrinter {
    private final InvoiceDevice device;

    public OldSystemAdapter(InvoiceDevice device) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void printInvoice(String code, double amount) {
        // TODO: 拼 InvoiceData 并调 device.print
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
