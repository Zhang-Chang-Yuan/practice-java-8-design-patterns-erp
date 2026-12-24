package erp.iterator.p3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

/** 过滤迭代器（装饰器）：hasNext 预读满足条件的元素，重复调用无副作用。 */
public class FilterIterator<T> implements Iterator<T> {
    private final Iterator<T> delegate;
    private final Predicate<T> predicate;
    private T nextItem;
    private boolean ready;

    public FilterIterator(Iterator<T> delegate, Predicate<T> predicate) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate 不能为空");
        }
        if (predicate == null) {
            throw new IllegalArgumentException("predicate 不能为空");
        }
        this.delegate = delegate;
        this.predicate = predicate;
    }

    public boolean hasNext() {
        if (ready) {
            return true;
        }
        while (delegate.hasNext()) {
            T candidate = delegate.next();
            if (predicate.test(candidate)) {
                nextItem = candidate;
                ready = true;
                return true;
            }
        }
        return false;
    }

    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("没有满足过滤条件的元素");
        }
        T result = nextItem;
        nextItem = null;
        ready = false;
        return result;
    }

    public void remove() {
        throw new UnsupportedOperationException("FilterIterator 不支持 remove");
    }
}
