package erp.decorator.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 订单行。 */
public class OrderLine {
    private final String itemCode;
    private final BigDecimal qty;
    private final BigDecimal price;

    public OrderLine(String itemCode, BigDecimal qty, BigDecimal price) {
        if (itemCode == null || itemCode.trim().isEmpty()) {
            throw new IllegalArgumentException("itemCode 不能为空");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("price 不能为负数");
        }
        this.itemCode = itemCode.trim();
        this.qty = qty;
        this.price = price;
    }

    public BigDecimal amount() {
        return qty.multiply(price).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getAmount() {
        return amount();
    }

    public String getItemCode() { return itemCode; }
    public BigDecimal getQty() { return qty; }
    public BigDecimal getPrice() { return price; }

    @Override
    public String toString() {
        return itemCode + " x" + qty.toPlainString() + " @ " + price.toPlainString()
                + " = " + amount().toPlainString();
    }
}
