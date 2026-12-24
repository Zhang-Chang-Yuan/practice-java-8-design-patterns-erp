package erp.adapter.p3;

import java.math.BigDecimal;

/** 发票数据。 */
public class InvoiceData {
    private String invoiceNo;
    private BigDecimal amount;
    private String buyer;
    private String items;

    public InvoiceData() {
    }

    public InvoiceData(String invoiceNo, BigDecimal amount, String buyer, String items) {
        this.invoiceNo = invoiceNo;
        this.amount = amount;
        this.buyer = buyer;
        this.items = items;
    }

    /** 生成简单 JSON，并对字符串里的双引号、反斜杠、换行做转义。 */
    public String toJson() {
        return "{\"invoiceNo\":\"" + jsonEscape(invoiceNo)
                + "\",\"amount\":" + (amount == null ? "null" : amount.toPlainString())
                + ",\"buyer\":\"" + jsonEscape(buyer)
                + "\",\"items\":\"" + jsonEscape(items) + "\"}";
    }

    public String getInvoiceNo() { return invoiceNo; }
    public void setInvoiceNo(String invoiceNo) { this.invoiceNo = invoiceNo; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getBuyer() { return buyer; }
    public void setBuyer(String buyer) { this.buyer = buyer; }
    public String getItems() { return items; }
    public void setItems(String items) { this.items = items; }

    private static String jsonEscape(String value) {
        if (value == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(value.length() + 8);
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '\\': sb.append("\\\\"); break;
                case '"': sb.append("\\\""); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default: sb.append(c); break;
            }
        }
        return sb.toString();
    }
}
