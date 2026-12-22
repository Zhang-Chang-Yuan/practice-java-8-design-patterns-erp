package erp.prototype.p2;

import java.util.*;
import java.math.BigDecimal;

/**
 * BOM 节点（可深克隆）
 */
public class BomNode implements Cloneable {
    private final String code;
    private final String name;
    private BigDecimal qty;
    private BomNode parent;
    private final List<BomNode> children = new ArrayList<BomNode>();

    public BomNode(String code, String name, BigDecimal qty) {
        // TODO: 赋值
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BomNode addChild(BomNode child) {
        // TODO: 维护 parent，返回 this 便于链式建树
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BomNode deepClone() {
        // TODO: 递归克隆；克隆体的 parent 指向克隆父节点
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal totalQtyOf(String materialCode) {
        // TODO: 累乘统计；注意自身命中时也要返回
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setQty(BigDecimal qty) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getQty() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getCode() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<BomNode> getChildren() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void printTree() {
        // TODO: 缩进打印
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
