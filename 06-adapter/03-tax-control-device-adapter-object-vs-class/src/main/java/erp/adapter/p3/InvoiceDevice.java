package erp.adapter.p3;

/**
 * 内部统一的开票设备接口
 */
public interface InvoiceDevice {
    /** TODO: 开票，返回发票号 */
    String print(InvoiceData data);

    /** TODO: 作废 */
    void cancel(String invoiceNo, String reason);

    /** TODO: 剩余票量 */
    int remain();
}
