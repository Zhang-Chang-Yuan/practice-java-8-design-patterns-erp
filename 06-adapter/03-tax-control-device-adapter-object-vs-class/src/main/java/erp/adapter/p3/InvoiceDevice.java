package erp.adapter.p3;

/** 内部统一的开票设备接口。 */
public interface InvoiceDevice {
    String print(InvoiceData data);

    void cancel(String invoiceNo, String reason);

    int remain();
}
