package erp.facade.p3;

import java.math.BigDecimal;

/** 对账差异项。 */
public class DiffItem {
    private final String poNo;
    private final String type;
    private final BigDecimal grnAmount;
    private final BigDecimal invoiceAmount;
    private final String remark;

    public DiffItem(String poNo, String type, BigDecimal grnAmount,
                    BigDecimal invoiceAmount, String remark) {
        if (poNo == null || poNo.trim().isEmpty()) {
            throw new IllegalArgumentException("poNo 不能为空");
        }
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("type 不能为空");
        }
        this.poNo = poNo.trim();
        this.type = type.trim();
        this.grnAmount = grnAmount;
        this.invoiceAmount = invoiceAmount;
        this.remark = remark == null ? "" : remark;
    }

    public String toCsv() {
        return escape(poNo) + "," + escape(type) + ","
                + (grnAmount == null ? "" : grnAmount.toPlainString()) + ","
                + (invoiceAmount == null ? "" : invoiceAmount.toPlainString()) + ","
                + escape(remark);
    }

    public String getPoNo() { return poNo; }
    public String getType() { return type; }
    public BigDecimal getGrnAmount() { return grnAmount; }
    public BigDecimal getInvoiceAmount() { return invoiceAmount; }
    public String getRemark() { return remark; }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }
        boolean quote = value.indexOf(',') >= 0 || value.indexOf('"') >= 0
                || value.indexOf('\n') >= 0 || value.indexOf('\r') >= 0;
        if (!quote) {
            return value;
        }
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
