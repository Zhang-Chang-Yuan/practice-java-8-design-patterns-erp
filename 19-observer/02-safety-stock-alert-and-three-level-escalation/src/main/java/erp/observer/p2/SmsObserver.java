package erp.observer.p2;

/**
 * 短信（优先级 2，5 分钟）
 */
public class SmsObserver implements StockObserver {
    public int priority() {
        // TODO: 2
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public long delayMillis() {
        // TODO: 5 分钟
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean supports(StockAlert a) {
        // TODO: 缺口比例超过 20% 才发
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
