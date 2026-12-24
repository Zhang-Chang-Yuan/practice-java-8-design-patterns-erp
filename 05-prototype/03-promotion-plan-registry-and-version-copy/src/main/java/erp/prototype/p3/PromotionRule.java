package erp.prototype.p3;

import java.math.BigDecimal;

/** 促销规则（可克隆）。字段均为不可变类型，浅拷贝即可得到独立副本。 */
public class PromotionRule implements Cloneable {
    private final String type;
    private final BigDecimal threshold;
    private BigDecimal amount;

    public PromotionRule(String type, BigDecimal threshold, BigDecimal amount) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("type 不能为空");
        }
        if (threshold == null || amount == null) {
            throw new IllegalArgumentException("threshold/amount 不能为空");
        }
        this.type = type.trim();
        this.threshold = threshold;
        this.amount = amount;
    }

    @Override
    public PromotionRule clone() {
        try {
            return (PromotionRule) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException("PromotionRule 不支持克隆", e);
        }
    }

    public void setAmount(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        this.amount = amount;
    }

    public BigDecimal getAmount() { return amount; }
    public String getType() { return type; }
    public BigDecimal getThreshold() { return threshold; }

    @Override
    public String toString() {
        return type + "{threshold=" + threshold.toPlainString()
                + ", amount=" + amount.toPlainString() + "}";
    }
}
