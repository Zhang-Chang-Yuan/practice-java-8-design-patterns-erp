package erp.template.p2;

import java.math.BigDecimal;

/** 审核单据。 */
public class Document {
    private final String docNo;
    private final String type;
    private final BigDecimal amount;
    private final int qty;

    public Document(String docNo, String type, BigDecimal amount, int qty) {
        if (docNo == null || docNo.trim().isEmpty()) {
            throw new IllegalArgumentException("docNo 不能为空");
        }
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("type 不能为空");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("amount 不能为空且不能为负");
        }
        if (qty < 0) {
            throw new IllegalArgumentException("qty 不能为负");
        }
        this.docNo = docNo.trim();
        this.type = type.trim();
        this.amount = amount;
        this.qty = qty;
    }

    public String getDocNo() { return docNo; }
    public String getType() { return type; }
    public BigDecimal getAmount() { return amount; }
    public int getQty() { return qty; }

    @Override
    public String toString() {
        return docNo + "[" + type + ", amount=" + amount.toPlainString() + ", qty=" + qty + "]";
    }
}
