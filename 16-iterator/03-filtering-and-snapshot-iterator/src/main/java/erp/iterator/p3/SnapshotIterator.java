package erp.iterator.p3;

import java.util.*;

/**
 * 快照迭代器
 */
public class SnapshotIterator implements Iterator<Order> {
    private final List<Order> snapshot;
    private int cursor;

    public SnapshotIterator(List<Order> source) {
        // TODO: 复制一份（浅拷贝即可，Order 不可变）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean hasNext() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Order next() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void remove() {
        // TODO: 抛 UnsupportedOperationException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
