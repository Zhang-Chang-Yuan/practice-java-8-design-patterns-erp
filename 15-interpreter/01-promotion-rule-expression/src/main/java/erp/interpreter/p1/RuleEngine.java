package erp.interpreter.p1;

import java.util.List;

/** 规则引擎：遍历规则表达式并汇总命中规则与优惠金额。 */
public class RuleEngine {
    public static RuleResult apply(List<Rule> rules, Condition ctx) {
        if (rules == null) {
            throw new IllegalArgumentException("rules 不能为空");
        }
        if (ctx == null) {
            throw new IllegalArgumentException("Condition 不能为空");
        }
        RuleResult result = new RuleResult();
        for (Rule rule : rules) {
            if (rule == null) {
                throw new IllegalArgumentException("规则列表不能包含 null");
            }
            if (rule.getExpression().interpret(ctx)) {
                result.add(rule);
            }
        }
        return result;
    }
}
