package erp.prototype.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** BOM 节点（支持整棵树深克隆）。 */
public class BomNode implements Cloneable {
    private final String code;
    private final String name;
    private BigDecimal qty;
    private BomNode parent;
    private final List<BomNode> children = new ArrayList<BomNode>();

    public BomNode(String code, String name, BigDecimal qty) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("qty 不能为空且不能为负数");
        }
        this.code = code.trim();
        this.name = name == null ? "" : name.trim();
        this.qty = qty;
    }

    /**
     * 添加子节点并维护 parent。子节点已有父节点时拒绝，避免悄悄破坏旧树。
     */
    public BomNode addChild(BomNode child) {
        if (child == null) {
            throw new IllegalArgumentException("child 不能为空");
        }
        if (child == this) {
            throw new IllegalArgumentException("节点不能把自己添加为子节点");
        }
        if (child.parent != null) {
            throw new IllegalStateException("节点 [" + child.code + "] 已有父节点 ["
                    + child.parent.code + "]，不能重复挂载");
        }
        child.parent = this;
        children.add(child);
        return this;
    }

    /**
     * 递归深克隆整棵树。私有 helper 在创建子节点时直接把 parent 指向克隆父节点，
     * 因此克隆树的 parent 引用绝不会指向原树。
     */
    public BomNode deepClone() {
        return deepCloneWithParent(null);
    }

    private BomNode deepCloneWithParent(BomNode clonedParent) {
        BomNode copy = new BomNode(code, name, qty);
        copy.parent = clonedParent;
        for (BomNode child : children) {
            copy.children.add(child.deepCloneWithParent(copy));
        }
        return copy;
    }

    /**
     * 按层级累乘用量，统计指定物料编码在整棵树中的总需求。
     */
    public BigDecimal totalQtyOf(String materialCode) {
        if (materialCode == null || materialCode.trim().isEmpty()) {
            throw new IllegalArgumentException("materialCode 不能为空");
        }
        return totalQtyOf(materialCode.trim(), BigDecimal.ONE);
    }

    private BigDecimal totalQtyOf(String materialCode, BigDecimal parentQty) {
        BigDecimal effectiveQty = parentQty.multiply(qty);
        BigDecimal total = BigDecimal.ZERO;
        if (code.equals(materialCode)) {
            total = total.add(effectiveQty);
        }
        for (BomNode child : children) {
            total = total.add(child.totalQtyOf(materialCode, effectiveQty));
        }
        return total;
    }

    public void setQty(BigDecimal qty) {
        if (qty == null || qty.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("qty 不能为空且不能为负数");
        }
        this.qty = qty;
    }

    public BigDecimal getQty() { return qty; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public BomNode getParent() { return parent; }

    public List<BomNode> getChildren() {
        return Collections.unmodifiableList(children);
    }

    public void printTree() {
        printTree(0);
    }

    private void printTree(int level) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < level; i++) {
            indent.append("  ");
        }
        System.out.println(indent + code + " " + name + " x" + qty.toPlainString());
        for (BomNode child : children) {
            child.printTree(level + 1);
        }
    }
}
