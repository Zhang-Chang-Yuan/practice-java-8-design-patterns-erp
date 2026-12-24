package erp.iterator.p2;

import java.util.Iterator;

/** BOM 树（Iterable），默认 DFS，可指定 BFS；levelOf 用 parent 循环上溯。 */
public class BomTree implements Iterable<BomNode> {
    private final BomNode root;

    public BomTree(BomNode root) {
        if (root == null) {
            throw new IllegalArgumentException("root 不能为空");
        }
        this.root = root;
    }

    public Iterator<BomNode> iterator() {
        return iterator(true);
    }

    public Iterator<BomNode> iterator(boolean depthFirst) {
        return new BomIterator(root, depthFirst);
    }

    public int levelOf(BomNode node) {
        if (node == null) {
            throw new IllegalArgumentException("node 不能为空");
        }
        int level = 0;
        BomNode current = node;
        while (current.getParent() != null) {
            current = current.getParent();
            level++;
        }
        if (current != root) {
            throw new IllegalArgumentException("节点不属于当前 BOM 树: " + node.getCode());
        }
        return level;
    }

    public int size() {
        int count = 0;
        for (BomNode ignored : this) {
            count++;
        }
        return count;
    }
}
