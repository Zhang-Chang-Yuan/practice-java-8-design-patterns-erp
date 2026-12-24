package erp.prototype.p1;

import java.math.BigDecimal;

/** 订单明细行（可克隆）。 */
public class OrderLine implements Cloneable {
    private String itemCode;
    private BigDecimal qty;
    private BigDecimal price;

    public OrderLine(String itemCode, BigDecimal qty, BigDecimal price) {
        if (itemCode == null || itemCode.trim().isEmpty()) {
            throw new IllegalArgumentException("itemCode 不能为空");
        }
        if (qty == null || price == null) {
            throw new IllegalArgumentException("qty/price 不能为空");
        }
        this.itemCode = itemCode.trim();
        this.qty = qty;
        this.price = price;
    }

    /**
     * 字段全是不可变类型（String、BigDecimal），浅拷贝 super.clone() 已足够，
     * 无需重新创建字段对象。
     */
    @Override
    public OrderLine clone() {
        try {
            return (OrderLine) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException("OrderLine 不支持克隆", e);
        }
    }

    public void setQty(BigDecimal qty) {
        if (qty == null) {
            throw new IllegalArgumentException("qty 不能为空");
        }
        this.qty = qty;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public String getItemCode() {
        return itemCode;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return itemCode + " x" + qty.toPlainString() + " @ " + price.toPlainString();
    }
}
