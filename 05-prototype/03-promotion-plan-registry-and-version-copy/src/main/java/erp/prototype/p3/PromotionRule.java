package erp.prototype.p3;

import java.math.BigDecimal;

/**
 * 促销规则（可克隆）
 */
public class PromotionRule implements Cloneable {
    private String type;
    private BigDecimal threshold;
    private BigDecimal amount;

    public PromotionRule(String type, BigDecimal threshold, BigDecimal amount) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PromotionRule clone() {
        // TODO: 独立副本
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setAmount(BigDecimal amount) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getAmount() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getType() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
