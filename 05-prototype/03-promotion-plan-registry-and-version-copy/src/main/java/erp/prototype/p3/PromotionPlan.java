package erp.prototype.p3;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 促销方案（可克隆）。 */
public class PromotionPlan implements Cloneable {
    private String code;
    private String name;
    private LocalDate start;
    private LocalDate end;
    private int version = 1;
    private List<PromotionRule> rules = new ArrayList<PromotionRule>();

    public PromotionPlan(String code, String name, LocalDate start, LocalDate end) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        if (start == null || end == null || end.isBefore(start)) {
            throw new IllegalArgumentException("生效区间非法: start=" + start + ", end=" + end);
        }
        this.code = code.trim();
        this.name = name.trim();
        this.start = start;
        this.end = end;
    }

    /**
     * 深拷贝规则列表、版本号 +1，并生成不冲突的副本 code。
     */
    @Override
    public PromotionPlan clone() {
        try {
            PromotionPlan copy = (PromotionPlan) super.clone();
            List<PromotionRule> clonedRules = new ArrayList<PromotionRule>(rules.size());
            for (PromotionRule rule : rules) {
                clonedRules.add(rule.clone());
            }
            copy.rules = clonedRules;
            copy.version = this.version + 1;
            copy.code = this.code + "-COPY" + copy.version;
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException("PromotionPlan 不支持克隆", e);
        }
    }

    public void addRule(PromotionRule rule) {
        if (rule == null) {
            throw new IllegalArgumentException("rule 不能为空");
        }
        rules.add(rule);
    }

    public List<PromotionRule> getRules() {
        return Collections.unmodifiableList(rules);
    }

    public void setStart(LocalDate start) {
        if (start == null) {
            throw new IllegalArgumentException("start 不能为空");
        }
        this.start = start;
    }

    public void setEnd(LocalDate end) {
        if (end == null) {
            throw new IllegalArgumentException("end 不能为空");
        }
        this.end = end;
    }

    /** 生效区间为闭区间：start/end 当天都算生效。 */
    public boolean isActive(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("date 不能为空");
        }
        return !date.isBefore(start) && !date.isAfter(end);
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public LocalDate getStart() { return start; }
    public LocalDate getEnd() { return end; }
    public int getVersion() { return version; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PromotionPlan{code='").append(code)
                .append("', name='").append(name)
                .append("', version=").append(version)
                .append(", start=").append(start)
                .append(", end=").append(end)
                .append(", rules=").append(rules.size()).append("}\n");
        for (PromotionRule rule : rules) {
            sb.append("  - ").append(rule).append('\n');
        }
        return sb.toString();
    }
}
