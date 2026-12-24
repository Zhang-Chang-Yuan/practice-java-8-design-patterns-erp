package erp.observer.p2;

/** 电话（优先级 3，15 分钟；缺口超过 50% 才打）。 */
public class CallObserver implements StockObserver {
    public int priority() {
        return 3;
    }

    public long delayMillis() {
        return 15L * 60L * 1000L;
    }

    public boolean supports(StockAlert a) {
        return a != null && a.isBelowSafety()
                && (long) a.getGap() * 100L > (long) a.getSafetyStock() * 50L;
    }

    public String channel() {
        return "CALL";
    }

    public void onLowStock(StockAlert a) {
        if (a == null) {
            throw new IllegalArgumentException("alert 不能为空");
        }
        System.out.println("[CALL] 电话告警: 物料=" + a.getItem()
                + ", 仓库=" + a.getWarehouse() + ", 缺口=" + a.getGap());
        a.markNotified(channel());
    }
}
