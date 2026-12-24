package erp.iterator.p3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

/** 过滤迭代器与快照迭代器验收演示。 */
public class Demo {
    public static void main(String[] args) {
        OrderCollection normalCollection = newCollection();
        testOrdinaryIteratorCme(normalCollection);
        testSnapshotAvoidsCme();
        testFilterChain();
        testFilterIteratorLookahead();
        System.out.println("[PASS] 16-3 过滤迭代器与快照迭代器全部验收项通过");
    }

    private static void testOrdinaryIteratorCme(OrderCollection collection) {
        Iterator<Order> iterator = collection.iterator();
        Order first = iterator.next();
        collection.remove(first.getOrderNo());
        try {
            iterator.next();
            throw new AssertionError("遍历中删除后普通迭代器应抛 ConcurrentModificationException");
        } catch (ConcurrentModificationException expected) {
            System.out.println("[PASS] 普通迭代器遍历中 remove 触发 CME: " + first);
        }
    }

    private static void testSnapshotAvoidsCme() {
        OrderCollection collection = newCollection();
        Iterable<Order> snapshotIterable = collection.snapshot();
        Iterator<Order> snapshot = snapshotIterable.iterator();

        List<String> seen = new ArrayList<String>();
        Order first = snapshot.next();
        seen.add(first.getOrderNo());
        // 遍历中删除元素：快照迭代器不受影响
        collection.remove(first.getOrderNo());
        collection.remove("SO003");
        while (snapshot.hasNext()) {
            seen.add(snapshot.next().getOrderNo());
        }
        check(seen.equals(Arrays.asList("SO001", "SO002", "SO003", "SO004", "SO005")),
                "快照应看到删除前的全部 5 条，实际=" + seen);
        check(collection.size() == 3, "原集合删除 2 条后应剩 3 条");
        try {
            snapshot.remove();
            throw new AssertionError("SnapshotIterator.remove 应抛 UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        System.out.println("[PASS] 快照迭代器遍历中删除不抛异常，仍看到删除前数据: " + seen);
    }

    private static void testFilterChain() {
        OrderCollection collection = newCollection();
        // 链式：status=PAID 且 amount>1000
        OrderCollection.FilteredIterable filtered = collection
                .filter(statusEquals("PAID"))
                .filter(amountGreaterThan(new BigDecimal("1000")));
        List<String> matched = new ArrayList<String>();
        for (Order order : filtered) {
            matched.add(order.getOrderNo());
        }
        check(matched.equals(Arrays.asList("SO001", "SO004")),
                "组合过滤应命中 SO001/SO004，实际=" + matched);
        System.out.println("[PASS] filter(PAID).filter(amount>1000) = " + matched);
    }

    private static void testFilterIteratorLookahead() {
        OrderCollection collection = newCollection();
        FilterIterator<Order> iterator = new FilterIterator<Order>(
                collection.iterator(), statusEquals("PAID"));
        check(iterator.hasNext() && iterator.hasNext() && iterator.hasNext(),
                "FilterIterator.hasNext 连续调用应一致");
        Order first = iterator.next();
        check("SO001".equals(first.getOrderNo()),
                "连续 hasNext 后 next 仍应是第一条匹配，实际=" + first);
        check(iterator.hasNext() && iterator.hasNext(), "再次连续 hasNext 应稳定");
        check("SO002".equals(iterator.next().getOrderNo()), "第二条匹配应为 SO002");
        check("SO004".equals(iterator.next().getOrderNo()), "第三条匹配应为 SO004");
        check(!iterator.hasNext() && !iterator.hasNext(), "耗尽后 hasNext 应为 false");
        try {
            iterator.next();
            throw new AssertionError("无元素时 next 应抛 NoSuchElementException");
        } catch (NoSuchElementException expected) {
            // 预期
        }
        try {
            iterator.remove();
            throw new AssertionError("FilterIterator.remove 应抛 UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }

        FilterIterator<Order> none = new FilterIterator<Order>(
                collection.iterator(), new Predicate<Order>() {
                    public boolean test(Order order) {
                        return false;
                    }
                });
        check(!none.hasNext() && !none.hasNext(), "无匹配时 hasNext 应为 false");
        try {
            none.next();
            throw new AssertionError("无匹配时 next 应抛 NoSuchElementException");
        } catch (NoSuchElementException expected) {
            // 预期
        }
        System.out.println("[PASS] FilterIterator 预读无副作用，next 空时抛 NoSuchElementException");
    }

    private static OrderCollection newCollection() {
        OrderCollection collection = new OrderCollection();
        collection.add(new Order("SO001", "PAID", new BigDecimal("1200.00")));
        collection.add(new Order("SO002", "PAID", new BigDecimal("800.00")));
        collection.add(new Order("SO003", "SHIPPED", new BigDecimal("1500.00")));
        collection.add(new Order("SO004", "PAID", new BigDecimal("2000.00")));
        collection.add(new Order("SO005", "CANCELLED", new BigDecimal("3000.00")));
        return collection;
    }

    private static Predicate<Order> statusEquals(final String expected) {
        return new Predicate<Order>() {
            public boolean test(Order order) {
                return order != null && expected.equals(order.getStatus());
            }
        };
    }

    private static Predicate<Order> amountGreaterThan(final BigDecimal threshold) {
        return new Predicate<Order>() {
            public boolean test(Order order) {
                return order != null && order.getAmount().compareTo(threshold) > 0;
            }
        };
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
