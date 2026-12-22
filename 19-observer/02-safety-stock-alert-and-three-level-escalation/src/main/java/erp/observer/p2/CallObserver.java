package erp.observer.p2;

/**
 * 电话（优先级 3，15 分钟）
 */
public class CallObserver implements StockObserver {
    public int priority() {
        // TODO: 3
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public long delayMillis() {
        // TODO: 15 分钟
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean supports(StockAlert a) {
        // TODO: 缺口超过 50% 才打
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String channel() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void onLowStock(StockAlert a) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
