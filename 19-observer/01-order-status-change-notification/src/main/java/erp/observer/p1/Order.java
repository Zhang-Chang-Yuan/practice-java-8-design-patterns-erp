package erp.observer.p1;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** 订单（主题实现）。这里不引用任何具体观察者类。 */
public class Order implements OrderSubject {
    private final String orderNo;
    private final BigDecimal amount;
    private String status = "CREATED";
    private final List<OrderObserver> observers = new ArrayList<OrderObserver>();

    public Order(String orderNo, BigDecimal amount) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        this.orderNo = orderNo.trim();
        this.amount = amount;
    }

    public synchronized void attach(OrderObserver o) {
        if (o == null) {
            throw new IllegalArgumentException("observer 不能为空");
        }
        // 同一观察者重复 attach 只保留一次
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    public synchronized void detach(OrderObserver o) {
        if (o != null) {
            observers.remove(o);
        }
    }

    public void notifyAll(OrderEvent e) {
        if (e == null) {
            throw new IllegalArgumentException("event 不能为空");
        }
        // 遍历副本：回调中 detach/attach 不会触发 CME
        List<OrderObserver> snapshot;
        synchronized (this) {
            snapshot = new ArrayList<OrderObserver>(observers);
        }
        for (OrderObserver observer : snapshot) {
            observer.onStatusChanged(e);
        }
    }

    public void changeStatus(String newStatus) {
        if (newStatus == null || newStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("newStatus 不能为空");
        }
        String from = status;
        String to = newStatus.trim();
        status = to;
        notifyAll(new OrderEvent(orderNo, from, to, amount));
    }

    public String getStatus() {
        return status;
    }

    public synchronized int observerCount() {
        return observers.size();
    }
}
