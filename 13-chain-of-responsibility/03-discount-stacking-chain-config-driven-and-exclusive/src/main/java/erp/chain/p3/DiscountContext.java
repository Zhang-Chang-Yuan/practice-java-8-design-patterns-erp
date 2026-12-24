package erp.chain.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 折扣上下文：原价、当前价、已应用规则、互斥终止标志与 30% 总折扣上限。 */
public class DiscountContext {
    private static final BigDecimal MAX_RATE = new BigDecimal("0.30");

    private final BigDecimal original;
    private BigDecimal current;
    private final String category;
    private final String memberLevel;
    private final List<String> applied = new ArrayList<String>();
    private boolean stopped;

    public DiscountContext(BigDecimal original, String category, String memberLevel) {
        if (original == null || original.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("原价必须大于 0，实际=" + original);
        }
        this.original = original.setScale(2, RoundingMode.HALF_UP);
        this.current = this.original;
        this.category = category == null ? "" : category.trim();
        this.memberLevel = memberLevel == null ? "" : memberLevel.trim();
    }

    public BigDecimal getOriginal() { return original; }
    public BigDecimal getCurrent() { return current; }
    public String getCategory() { return category; }
    public String getMemberLevel() { return memberLevel; }

    /**
     * 记录应用规则并设置新金额。若累计折扣超过 30%，截断到原价的 70%，
     * 并在 applied 条目上追加 [已触顶] 标记。
     */
    public void apply(String rule, BigDecimal amount) {
        if (rule == null || rule.trim().isEmpty()) {
            throw new IllegalArgumentException("rule 不能为空");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        BigDecimal minimum = original.multiply(BigDecimal.ONE.subtract(MAX_RATE))
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal candidate = amount.setScale(2, RoundingMode.HALF_UP);
        boolean capped = candidate.compareTo(minimum) < 0;
        if (capped) {
            candidate = minimum;
        }
        this.current = candidate;
        this.applied.add(capped ? rule.trim() + "[已触顶]" : rule.trim());
    }

    /** 互斥跳过时记录原因，不视为该折扣已生效。 */
    public void recordSkip(String rule, String reason) {
        applied.add(rule + "[SKIPPED:" + reason + "]");
    }

    public boolean hasApplied(String rule) {
        if (rule == null) {
            return false;
        }
        for (String item : applied) {
            if (item.equals(rule) || item.startsWith(rule + "[已触顶")) {
                return true;
            }
        }
        return false;
    }

    public void stop() {
        this.stopped = true;
    }

    public boolean isStopped() {
        return stopped;
    }

    public List<String> getApplied() {
        return Collections.unmodifiableList(applied);
    }

    public String toString() {
        return "DiscountContext{original=" + original.toPlainString()
                + ", current=" + current.toPlainString()
                + ", category='" + category + "', memberLevel='" + memberLevel
                + "', stopped=" + stopped + ", applied=" + applied + "}";
    }
}
