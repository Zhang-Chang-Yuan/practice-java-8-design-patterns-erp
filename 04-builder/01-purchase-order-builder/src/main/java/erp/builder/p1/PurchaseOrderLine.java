package erp.builder.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 采购明细行（不可变）。 */
public class PurchaseOrderLine {
    private final String itemCode;
    private final BigDecimal qty;
    private final BigDecimal unitPrice;

    public PurchaseOrderLine(String itemCode, BigDecimal qty, BigDecimal unitPrice) {
        this.itemCode = itemCode;
        this.qty = qty;
        this.unitPrice = unitPrice;
    }

    /** 行金额 = 数量 * 单价，HALF_UP 保留 2 位。 */
    public BigDecimal amount() {
        return qty.multiply(unitPrice).setScale(2, RoundingMode.HALF_UP);
    }

    public String getItemCode() {
        return itemCode;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}
