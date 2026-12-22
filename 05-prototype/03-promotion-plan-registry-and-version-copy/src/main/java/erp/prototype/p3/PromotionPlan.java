package erp.prototype.p3;

import java.util.*;
import java.time.*;

/**
 * 促销方案（可克隆）
 */
public class PromotionPlan implements Cloneable {
    private String code;
    private String name;
    private LocalDate start;
    private LocalDate end;
    private int version = 1;
    private List<PromotionRule> rules = new ArrayList<PromotionRule>();

    public PromotionPlan(String code, String name, LocalDate start, LocalDate end) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PromotionPlan clone() {
        // TODO: 深拷贝 rules + version+1 + code 重命名
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void addRule(PromotionRule rule) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<PromotionRule> getRules() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setStart(LocalDate start) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setEnd(LocalDate end) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isActive(LocalDate date) {
        // TODO: 闭区间判断
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
