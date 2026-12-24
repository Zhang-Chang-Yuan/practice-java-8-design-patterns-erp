package erp.facade.p3;

import java.math.BigDecimal;
import java.time.LocalDate;

/** 发票记录。 */
public class InvoiceRecord {
    private final String supplier;
    private final String poNo;
    private final String invoiceNo;
    private final BigDecimal amount;
    private final LocalDate date;

    public InvoiceRecord(String supplier, String poNo, String invoiceNo,
                         BigDecimal amount, LocalDate date) {
        if (supplier == null || supplier.trim().isEmpty() || poNo == null || poNo.trim().isEmpty()) {
            throw new IllegalArgumentException("supplier/poNo 不能为空");
        }
        if (invoiceNo == null || invoiceNo.trim().isEmpty()) {
            throw new IllegalArgumentException("invoiceNo 不能为空");
        }
        if (amount == null || date == null) {
            throw new IllegalArgumentException("amount/date 不能为空");
        }
        this.supplier = supplier.trim();
        this.poNo = poNo.trim();
        this.invoiceNo = invoiceNo.trim();
        this.amount = amount;
        this.date = date;
    }

    public String getSupplier() { return supplier; }
    public String getPoNo() { return poNo; }
    public String getInvoiceNo() { return invoiceNo; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDate() { return date; }
}
