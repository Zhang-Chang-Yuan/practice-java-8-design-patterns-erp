package erp.iterator.p3;

import java.util.*;
import java.util.function.*;

/**
 * 订单集合（聚合）
 */
public class OrderCollection implements Iterable<Order> {
    private final List<Order> orders = new ArrayList<Order>();

    public void add(Order o) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void remove(String orderNo) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Iterator<Order> iterator() {
        // TODO: 直接返回内部 List 的迭代器（用于演示 CME）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Iterable<Order> snapshot() {
        // TODO: 返回基于快照的 Iterable
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Iterable<Order> filter(Predicate<Order> p) {
        // TODO: 返回基于过滤迭代器的 Iterable，可与其他 filter 组合
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
