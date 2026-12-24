package erp.visitor.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 自制件（可含子件）。 */
public class AssemblyNode implements BomElement {
    private final String code;
    private final String name;
    private final BigDecimal laborCost;
    private final BigDecimal qty;
    private final List<BomElement> children = new ArrayList<BomElement>();

    public AssemblyNode(String code, String name, BigDecimal laborCost, BigDecimal qty) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        if (laborCost == null || laborCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("laborCost 不能为空且不能为负");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        this.code = code.trim();
        this.name = name.trim();
        this.laborCost = laborCost;
        this.qty = qty;
    }

    public void accept(BomVisitor v) {
        v.visit(this);
    }

    public String code() { return code; }
    public String getName() { return name; }
    public BigDecimal getLaborCost() { return laborCost; }
    public BigDecimal getQty() { return qty; }

    public List<BomElement> getChildren() {
        return Collections.unmodifiableList(new ArrayList<BomElement>(children));
    }

    public AssemblyNode add(BomElement child) {
        if (child == null) {
            throw new IllegalArgumentException("child 不能为空");
        }
        if (child == this) {
            throw new IllegalArgumentException("节点不能把自己作为子件: " + code);
        }
        children.add(child);
        return this;
    }
}
