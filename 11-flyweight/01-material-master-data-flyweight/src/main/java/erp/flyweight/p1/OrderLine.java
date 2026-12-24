package erp.flyweight.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 订单行：外在状态（行号、数量、单价）与物料享元引用。 */
public class OrderLine {
    private final int lineNo;
    private final MaterialFlyweight material;
    private final BigDecimal qty;
    private final BigDecimal price;

    public OrderLine(int lineNo, MaterialFlyweight material, BigDecimal qty, BigDecimal price) {
        if (material == null) {
            throw new IllegalArgumentException("material 不能为空");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("price 不能为负数");
        }
        this.lineNo = lineNo;
        this.material = material;
        this.qty = qty;
        this.price = price;
    }

    /** 含税金额 = qty * price * (1 + 物料税率)，保留 2 位。 */
    public BigDecimal amount() {
        return qty.multiply(price)
                .multiply(BigDecimal.ONE.add(material.getTaxRate()))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public MaterialFlyweight getMaterial() {
        return material;
    }

    @Override
    public String toString() {
        return "OrderLine{lineNo=" + lineNo + ", material=" + material.getCode()
                + ", qty=" + qty.toPlainString() + ", price=" + price.toPlainString()
                + ", amount=" + amount().toPlainString() + "}";
    }
}
