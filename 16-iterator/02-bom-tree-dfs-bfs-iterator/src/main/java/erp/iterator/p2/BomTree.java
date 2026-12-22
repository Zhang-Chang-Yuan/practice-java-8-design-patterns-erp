package erp.iterator.p2;

import java.util.*;

/**
 * BOM 树（Iterable）
 */
public class BomTree implements Iterable<BomNode> {
    private final BomNode root;

    public BomTree(BomNode root) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Iterator<BomNode> iterator() {
        // TODO: 默认 DFS
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Iterator<BomNode> iterator(boolean depthFirst) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int levelOf(BomNode node) {
        // TODO: 沿 parent 上溯计数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int size() {
        // TODO: 遍历计数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
