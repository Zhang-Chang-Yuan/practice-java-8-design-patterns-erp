package erp.observer.p2;

/** 短信（优先级 2，5 分钟；缺口超过 20% 才发）。 */
public class SmsObserver implements StockObserver {
    public int priority() {
        return 2;
    }

    public long delayMillis() {
        return 5L * 60L * 1000L;
    }

    public boolean supports(StockAlert a) {
        return a != null && a.isBelowSafety()
                && (long) a.getGap() * 100L > (long) a.getSafetyStock() * 20L;
    }

    public String channel() {
        return "SMS";
    }

    public void onLowStock(StockAlert a) {
        if (a == null) {
            throw new IllegalArgumentException("alert 不能为空");
        }
        System.out.println("[SMS] 短信告警: 物料=" + a.getItem()
                + ", 仓库=" + a.getWarehouse() + ", 缺口比例="
                + percent(a) + "%");
        a.markNotified(channel());
    }

    private static String percent(StockAlert a) {
        if (a.getSafetyStock() == 0) {
            return "N/A";
        }
        return String.valueOf(a.getGap() * 100 / a.getSafetyStock());
    }
}
