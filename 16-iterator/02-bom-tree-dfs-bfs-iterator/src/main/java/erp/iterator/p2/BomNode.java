package erp.iterator.p2;

import java.util.*;

/**
 * BOM 节点
 */
public class BomNode {
    private final String code;
    private final String name;
    private final List<BomNode> children = new ArrayList<BomNode>();
    private BomNode parent;

    public BomNode(String code, String name) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BomNode addChild(BomNode child) {
        // TODO: 设置 parent 并返回 this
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

    public BomNode getParent() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
