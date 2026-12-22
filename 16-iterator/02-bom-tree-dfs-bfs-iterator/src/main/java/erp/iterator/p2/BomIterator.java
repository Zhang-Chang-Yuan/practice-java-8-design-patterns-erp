package erp.iterator.p2;

import java.util.*;

/**
 * 树迭代器（DFS/BFS）
 */
public class BomIterator implements Iterator<BomNode> {
    private final Deque<BomNode> stack = new ArrayDeque<BomNode>();

    public BomIterator(BomNode root, boolean depthFirst) {
        // TODO: 初始化栈/队列
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean hasNext() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BomNode next() {
        // TODO: 取出并压入子节点（DFS 逆序压入以保证顺序）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void remove() {
        // TODO: 抛 UnsupportedOperationException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
