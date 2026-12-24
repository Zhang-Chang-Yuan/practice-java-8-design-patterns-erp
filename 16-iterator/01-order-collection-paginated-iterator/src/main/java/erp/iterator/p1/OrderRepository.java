package erp.iterator.p1;

import java.util.ArrayList;
import java.util.List;

/** 订单仓储（聚合对象）。 */
public class OrderRepository {
    private final List<Order> orders = new ArrayList<Order>();

    public void add(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("order 不能为空");
        }
        orders.add(order);
    }

    public int size() {
        return orders.size();
    }

    public PageIterator iterator(int pageSize) {
        if (pageSize <= 0) {
            throw new IllegalArgumentException("pageSize 必须大于 0，实际=" + pageSize);
        }
        return new PageIterator(orders, pageSize);
    }
}
