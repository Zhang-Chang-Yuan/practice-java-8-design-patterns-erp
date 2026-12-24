package erp.facade.p3;

import java.math.BigDecimal;
import java.time.LocalDate;

/** 采购入库记录。 */
public class PurchaseRecord {
    private final String supplier;
    private final String poNo;
    private final BigDecimal amount;
    private final LocalDate date;

    public PurchaseRecord(String supplier, String poNo, BigDecimal amount, LocalDate date) {
        if (supplier == null || supplier.trim().isEmpty() || poNo == null || poNo.trim().isEmpty()) {
            throw new IllegalArgumentException("supplier/poNo 不能为空");
        }
        if (amount == null || date == null) {
            throw new IllegalArgumentException("amount/date 不能为空");
        }
        this.supplier = supplier.trim();
        this.poNo = poNo.trim();
        this.amount = amount;
        this.date = date;
    }

    public String getSupplier() { return supplier; }
    public String getPoNo() { return poNo; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDate() { return date; }
}
