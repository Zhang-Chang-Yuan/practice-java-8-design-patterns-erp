package erp.iterator.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** BOM 节点：code/name/qty/children，addChild 维护 parent。 */
public class BomNode {
    private final String code;
    private final String name;
    private final BigDecimal qty;
    private final List<BomNode> children = new ArrayList<BomNode>();
    private BomNode parent;

    public BomNode(String code, String name) {
        this(code, name, BigDecimal.ONE);
    }

    public BomNode(String code, String name, BigDecimal qty) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        this.code = code.trim();
        this.name = name.trim();
        this.qty = qty;
    }

    public BomNode addChild(BomNode child) {
        if (child == null) {
            throw new IllegalArgumentException("child 不能为空");
        }
        if (child == this) {
            throw new IllegalArgumentException("节点不能把自己添加为子节点: " + code);
        }
        if (child.parent != null && child.parent != this) {
            throw new IllegalArgumentException("节点已有父节点: " + child.code);
        }
        if (!children.contains(child)) {
            children.add(child);
            child.parent = this;
        }
        return this;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public BigDecimal getQty() { return qty; }
    public BomNode getParent() { return parent; }

    public List<BomNode> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String toString() {
        return code + "(" + name + ")";
    }
}
