package erp.iterator.p3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** 快照迭代器：构造时复制列表结构，遍历期间外部修改不影响本次遍历。 */
public class SnapshotIterator<T> implements Iterator<T> {
    private final List<T> snapshot;
    private int cursor;

    public SnapshotIterator(List<T> source) {
        if (source == null) {
            throw new IllegalArgumentException("source 不能为空");
        }
        this.snapshot = new ArrayList<T>(source);
    }

    public boolean hasNext() {
        return cursor < snapshot.size();
    }

    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("快照迭代器没有更多元素");
        }
        return snapshot.get(cursor++);
    }

    public void remove() {
        throw new UnsupportedOperationException("SnapshotIterator 不支持 remove");
    }
}
