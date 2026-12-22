package erp.builder.p1;

import java.math.BigDecimal;

/**
 * 采购明细行（不可变）
 */
public class PurchaseOrderLine {
    private final String itemCode;
    private final BigDecimal qty;
    private final BigDecimal unitPrice;

    public PurchaseOrderLine(String itemCode, BigDecimal qty, BigDecimal unitPrice) {
        // TODO: 赋值；金额 = qty * unitPrice 保留 2 位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal amount() {
        // TODO: 行金额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getItemCode() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getQty() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getUnitPrice() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
