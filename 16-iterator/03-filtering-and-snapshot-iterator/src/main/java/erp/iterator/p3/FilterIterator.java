package erp.iterator.p3;

import java.util.*;
import java.util.function.*;

/**
 * 过滤迭代器（装饰器）
 */
public class FilterIterator implements Iterator<Order> {
    private final Iterator<Order> delegate;
    private final Predicate<Order> predicate;
    private Order nextItem;
    private boolean ready;

    public FilterIterator(Iterator<Order> delegate, Predicate<Order> predicate) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean hasNext() {
        // TODO: 预读下一个满足条件的元素
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Order next() {
        // TODO: 没有则抛 NoSuchElementException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void remove() {
        // TODO: 抛 UnsupportedOperationException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
