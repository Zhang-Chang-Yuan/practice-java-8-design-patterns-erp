package erp.iterator.p2;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** 显式栈/队列实现的 BOM 树迭代器，不使用递归。 */
public class BomIterator implements Iterator<BomNode> {
    private final Deque<BomNode> stack = new ArrayDeque<BomNode>();
    private final boolean depthFirst;

    public BomIterator(BomNode root, boolean depthFirst) {
        this.depthFirst = depthFirst;
        if (root != null) {
            if (depthFirst) {
                stack.push(root);
            } else {
                stack.addLast(root);
            }
        }
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    public BomNode next() {
        if (stack.isEmpty()) {
            throw new NoSuchElementException("没有更多 BOM 节点");
        }
        BomNode node;
        if (depthFirst) {
            // DFS：用 Deque 当栈
            node = stack.pop();
            List<BomNode> children = node.getChildren();
            // 逆序压栈，弹出时才能保持 children 原始顺序
            for (int i = children.size() - 1; i >= 0; i--) {
                stack.push(children.get(i));
            }
        } else {
            // BFS：用 Deque 当队列
            node = stack.pollFirst();
            for (BomNode child : node.getChildren()) {
                stack.addLast(child);
            }
        }
        return node;
    }

    public void remove() {
        throw new UnsupportedOperationException("BomIterator 不支持 remove");
    }
}
