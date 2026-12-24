package erp.factorymethod.p3;

import java.math.BigDecimal;

/**
 * 入库明细行。
 */
public class InboundLine {
    private final String itemCode;
    private final BigDecimal qty;
    private final String batchNo;
    private final int lineNumber;

    public InboundLine(String itemCode, BigDecimal qty, String batchNo) {
        this(itemCode, qty, batchNo, 0);
    }

    public InboundLine(String itemCode, BigDecimal qty, String batchNo, int lineNumber) {
        this.itemCode = itemCode;
        this.qty = qty;
        this.batchNo = (batchNo == null || batchNo.trim().isEmpty()) ? "NA" : batchNo.trim();
        this.lineNumber = lineNumber;
    }

    public String getItemCode() {
        return itemCode;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    @Override
    public String toString() {
        return "InboundLine{itemCode='" + itemCode + "', qty=" + qty
                + ", batchNo='" + batchNo + "', lineNumber=" + lineNumber + "}";
    }
}
