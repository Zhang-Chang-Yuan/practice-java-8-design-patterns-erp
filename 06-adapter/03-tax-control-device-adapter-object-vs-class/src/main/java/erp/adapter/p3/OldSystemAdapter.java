package erp.adapter.p3;

import java.math.BigDecimal;

/** 反向适配：把任意 InvoiceDevice 适配给只认 LegacyPrinter 的老系统。 */
public class OldSystemAdapter extends LegacyPrinter {
    private final InvoiceDevice device;
    private String lastPrintedInvoiceNo;

    public OldSystemAdapter(InvoiceDevice device) {
        if (device == null) {
            throw new IllegalArgumentException("device 不能为空");
        }
        this.device = device;
    }

    @Override
    public void printInvoice(String code, double amount) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount < 0) {
            throw new IllegalArgumentException("amount 非法: " + amount);
        }
        // 从 double 边界转 BigDecimal 时用 valueOf，避免 new BigDecimal(0.1) 的二进制误差
        BigDecimal amountValue = BigDecimal.valueOf(amount);
        InvoiceData data = new InvoiceData(code.trim(), amountValue, "老系统客户", "LEGACY-PRINT");
        String invoiceNo = device.print(data);
        this.lastPrintedInvoiceNo = invoiceNo;
        System.out.println("[OLD-SYSTEM-ADAPTER] 老系统调用成功，内部设备返回发票号=" + invoiceNo);
    }

    public String getLastPrintedInvoiceNo() {
        return lastPrintedInvoiceNo;
    }
}
