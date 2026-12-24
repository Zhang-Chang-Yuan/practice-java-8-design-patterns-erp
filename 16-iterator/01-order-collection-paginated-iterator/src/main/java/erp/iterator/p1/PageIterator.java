package erp.iterator.p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** 分页迭代器：每次 next() 返回一页（不可修改副本），末页不足 pageSize 也返回。 */
public class PageIterator implements Iterator<List<Order>> {
    private final List<Order> source;
    private final int pageSize;
    private int cursor;

    public PageIterator(List<Order> source, int pageSize) {
        if (source == null) {
            throw new IllegalArgumentException("source 不能为空");
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("pageSize 必须大于 0，实际=" + pageSize);
        }
        this.source = source;
        this.pageSize = pageSize;
    }

    public boolean hasNext() {
        return cursor < source.size();
    }

    public List<Order> next() {
        if (!hasNext()) {
            throw new NoSuchElementException("没有更多分页");
        }
        int end = Math.min(cursor + pageSize, source.size());
        List<Order> page = new ArrayList<Order>(source.subList(cursor, end));
        cursor = end;
        // 返回副本而不是 subList 视图，调用方修改不影响原集合
        return Collections.unmodifiableList(page);
    }

    public void remove() {
        throw new UnsupportedOperationException("PageIterator 不支持 remove");
    }

    /** 加分项：总页数。 */
    public int totalPages() {
        if (source.isEmpty()) {
            return 0;
        }
        return (source.size() + pageSize - 1) / pageSize;
    }

    /** 加分项：当前已返回的页数（从 0 开始，表示尚未取页）。 */
    public int currentPage() {
        return (cursor + pageSize - 1) / pageSize;
    }
}
