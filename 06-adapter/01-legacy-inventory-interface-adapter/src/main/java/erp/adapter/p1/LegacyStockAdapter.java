package erp.adapter.p1;

import java.math.BigDecimal;

/**
 * 适配器（对象适配器）
 */
public class LegacyStockAdapter implements StockService {
    private final LegacyStockApi legacy;

    public LegacyStockAdapter(LegacyStockApi legacy) {
        // TODO: 注入被适配者
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean deduct(String item, BigDecimal qty, String wh) {
        // TODO: 数量转换 + 取负 + 结果码翻译
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal available(String item, String wh) {
        // TODO: 调 queryStock 并转 BigDecimal，捕获 LegacyException 转业务异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private int toInt(BigDecimal qty) {
        // TODO: 小数或负数直接拒绝，消息带原值
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
