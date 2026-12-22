package erp.observer.p2;

/**
 * 站内消息（优先级 1）
 */
public class InAppObserver implements StockObserver {
    public int priority() {
        // TODO: 1
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public long delayMillis() {
        // TODO: 0
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean supports(StockAlert a) {
        // TODO: 只关心低于安全库存
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String channel() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void onLowStock(StockAlert a) {
        // TODO: 打印并 markNotified
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
