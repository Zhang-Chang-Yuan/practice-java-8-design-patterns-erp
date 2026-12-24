package erp.bridge.p2;

import java.math.BigDecimal;

/** 库存告警通知。 */
public class StockAlertNotification extends Notification {
    private final String item;
    private final BigDecimal gap;

    public StockAlertNotification(String bizNo, String item, BigDecimal gap) {
        super(bizNo);
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (gap == null || gap.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("gap 不能为空且不能为负数");
        }
        this.item = item.trim();
        this.gap = gap;
    }

    protected String subject() {
        return "库存告警";
    }

    protected String body() {
        return "物料 " + item + " 缺口数量 " + gap.toPlainString();
    }

    public int priority() {
        return 2;
    }
}
