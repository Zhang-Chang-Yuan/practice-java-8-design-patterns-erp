package erp.observer.p1;

/**
 * 仓库通知（备货）
 */
public class WarehouseNotifier implements OrderObserver {
    public void onStatusChanged(OrderEvent e) {
        // TODO: 仅在 PAID 时生成备货单
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
