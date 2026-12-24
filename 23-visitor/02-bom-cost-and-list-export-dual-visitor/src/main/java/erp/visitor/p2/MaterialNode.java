package erp.visitor.p2;

import java.math.BigDecimal;

/** 采购件。 */
public class MaterialNode implements BomElement {
    private final String code;
    private final String name;
    private final BigDecimal unitPrice;
    private final BigDecimal qty;

    public MaterialNode(String code, String name, BigDecimal unitPrice, BigDecimal qty) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("unitPrice 不能为空且不能为负");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        this.code = code.trim();
        this.name = name.trim();
        this.unitPrice = unitPrice;
        this.qty = qty;
    }

    public void accept(BomVisitor v) {
        v.visit(this);
    }

    public String code() { return code; }
    public String getName() { return name; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public BigDecimal getQty() { return qty; }
}
