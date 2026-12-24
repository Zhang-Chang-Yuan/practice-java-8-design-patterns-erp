package erp.iterator.p3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/** 订单集合（聚合对象），提供普通迭代、快照迭代与可链式过滤迭代。 */
public class OrderCollection implements Iterable<Order> {
    private final List<Order> orders = new ArrayList<Order>();

    public void add(Order o) {
        if (o == null) {
            throw new IllegalArgumentException("order 不能为空");
        }
        orders.add(o);
    }

    public void remove(String orderNo) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        Iterator<Order> iterator = orders.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getOrderNo().equals(orderNo.trim())) {
                iterator.remove();
            }
        }
    }

    /** 直接返回内部 List 的迭代器，用于演示遍历期间修改触发 CME。 */
    public Iterator<Order> iterator() {
        return orders.iterator();
    }

    /** 调用时即复制快照；后续 add/remove 不影响该 Iterable。 */
    public Iterable<Order> snapshot() {
        final List<Order> copy = new ArrayList<Order>(orders);
        return new Iterable<Order>() {
            public Iterator<Order> iterator() {
                return new SnapshotIterator<Order>(copy);
            }
        };
    }

    /** 返回带 filter 方法的 Iterable，从而支持 filter(...).filter(...) 链式组合。 */
    public FilteredIterable filter(Predicate<Order> predicate) {
        return new FilteredIterable(this, predicate);
    }

    public int size() {
        return orders.size();
    }

    /** 可继续链式组合的过滤 Iterable。 */
    public static class FilteredIterable implements Iterable<Order> {
        private final Iterable<Order> source;
        private final Predicate<Order> predicate;

        public FilteredIterable(Iterable<Order> source, Predicate<Order> predicate) {
            if (source == null || predicate == null) {
                throw new IllegalArgumentException("source/predicate 不能为空");
            }
            this.source = source;
            this.predicate = predicate;
        }

        public Iterator<Order> iterator() {
            return new FilterIterator<Order>(source.iterator(), predicate);
        }

        public FilteredIterable filter(Predicate<Order> nextPredicate) {
            return new FilteredIterable(this, nextPredicate);
        }
    }
}
