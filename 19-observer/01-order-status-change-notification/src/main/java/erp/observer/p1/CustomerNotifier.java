package erp.observer.p1;

/**
 * 客户通知（邮件）
 */
public class CustomerNotifier implements OrderObserver {
    public void onStatusChanged(OrderEvent e) {
        // TODO: 打印 [EMAIL] 客户：订单 xxx 状态变为 yyy
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
