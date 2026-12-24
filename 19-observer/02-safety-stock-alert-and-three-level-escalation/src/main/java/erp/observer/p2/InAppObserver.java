package erp.observer.p2;

/** 站内消息（优先级 1，延迟 0）。 */
public class InAppObserver implements StockObserver {
    public int priority() {
        return 1;
    }

    public long delayMillis() {
        return 0L;
    }

    public boolean supports(StockAlert a) {
        return a != null && a.isBelowSafety();
    }

    public String channel() {
        return "IN_APP";
    }

    public void onLowStock(StockAlert a) {
        if (a == null) {
            throw new IllegalArgumentException("alert 不能为空");
        }
        System.out.println("[IN_APP] 站内消息: 物料=" + a.getItem()
                + ", 仓库=" + a.getWarehouse() + ", 可用=" + a.getAvailable()
                + ", 安全库存=" + a.getSafetyStock() + ", 缺口=" + a.getGap());
        a.markNotified(channel());
    }
}
