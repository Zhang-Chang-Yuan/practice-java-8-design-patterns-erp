package erp.interpreter.p1;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 一次规则求值结果：命中的规则名与优惠合计。 */
public class RuleResult {
    private final List<String> hitRuleNames = new ArrayList<String>();
    private BigDecimal totalDiscount = BigDecimal.ZERO;

    void add(Rule rule) {
        hitRuleNames.add(rule.getName());
        totalDiscount = totalDiscount.add(rule.getDiscount());
    }

    public List<String> getHitRuleNames() {
        return Collections.unmodifiableList(hitRuleNames);
    }

    public BigDecimal getTotalDiscount() {
        return totalDiscount;
    }

    public int hitCount() {
        return hitRuleNames.size();
    }

    @Override
    public String toString() {
        return "RuleResult{hitRuleNames=" + hitRuleNames
                + ", totalDiscount=" + totalDiscount.toPlainString() + "}";
    }
}
