package erp.observer.p1;

import java.util.*;
import java.math.BigDecimal;

/**
 * 订单（主题实现）
 */
public class Order implements OrderSubject {
    private final String orderNo;
    private final BigDecimal amount;
    private String status = "CREATED";
    private final List<OrderObserver> observers = new ArrayList<OrderObserver>();

    public Order(String orderNo, BigDecimal amount) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void attach(OrderObserver o) {
        // TODO: 拒绝重复
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void detach(OrderObserver o) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void notifyAll(OrderEvent e) {
        // TODO: 遍历 new ArrayList<>(observers)
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void changeStatus(String newStatus) {
        // TODO: 更新状态后构造 OrderEvent 并通知
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getStatus() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
