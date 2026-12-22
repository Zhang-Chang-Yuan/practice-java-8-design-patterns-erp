package erp.iterator.p1;

import java.util.*;

/**
 * 分页迭代器
 */
public class PageIterator implements Iterator<List<Order>> {
    private final List<Order> source;
    private final int pageSize;
    private int cursor;

    public PageIterator(List<Order> source, int pageSize) {
        // TODO: 校验 pageSize > 0
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean hasNext() {
        // TODO: cursor < size
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<Order> next() {
        // TODO: 取 [cursor, min(cursor+pageSize, size))，返回不可修改列表
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void remove() {
        // TODO: 抛 UnsupportedOperationException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
