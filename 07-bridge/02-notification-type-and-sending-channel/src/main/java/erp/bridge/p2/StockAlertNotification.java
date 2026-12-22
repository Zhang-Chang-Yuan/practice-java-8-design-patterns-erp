package erp.bridge.p2;

import java.math.BigDecimal;

/**
 * 库存告警通知
 */
public class StockAlertNotification extends Notification {
    public StockAlertNotification(String bizNo, String item, BigDecimal gap) {
        super(bizNo);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected String subject() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected String body() {
        // TODO: 含物料与缺口数量
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
