package erp.observer.p1;

/**
 * 财务通知（开票）
 */
public class FinanceNotifier implements OrderObserver {
    public void onStatusChanged(OrderEvent e) {
        // TODO: 仅在 PAID 时开票，打印金额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
