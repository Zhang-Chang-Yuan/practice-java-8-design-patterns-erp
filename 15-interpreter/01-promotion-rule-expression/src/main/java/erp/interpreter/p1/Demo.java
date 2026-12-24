package erp.interpreter.p1;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/** 促销规则表达式验收演示。 */
public class Demo {
    public static void main(String[] args) {
        Expression r1Expr = new AndExpression(
                new AmountGreaterThan(new BigDecimal("1000")), new IsNewCustomer());
        Expression r2Expr = new AndExpression(
                new CategoryEquals("家电"), new AmountGreaterThan(new BigDecimal("500")));
        Expression r3Expr = new OrExpression(
                new AmountGreaterThan(new BigDecimal("5000")), new IsNewCustomer());
        List<Rule> rules = Arrays.asList(
                new Rule("新客满1000减100", r1Expr, new BigDecimal("100")),
                new Rule("家电满500减50", r2Expr, new BigDecimal("50")),
                new Rule("大额或新客减30", r3Expr, new BigDecimal("30")));

        check("((金额 > 1000) AND 新客)".equals(r1Expr.toString()),
                "toString 应可读: " + r1Expr);

        List<Condition> datasets = Arrays.asList(
                new Condition(new BigDecimal("800"), "家电", false),
                new Condition(new BigDecimal("6000"), "服装", false),
                new Condition(new BigDecimal("200"), "服装", false),
                new Condition(new BigDecimal("700"), "服装", false));

        int totalHits = 0;
        BigDecimal totalDiscount = BigDecimal.ZERO;
        for (int i = 0; i < datasets.size(); i++) {
            Condition ctx = datasets.get(i);
            RuleResult result = RuleEngine.apply(rules, ctx);
            totalHits += result.hitCount();
            totalDiscount = totalDiscount.add(result.getTotalDiscount());
            System.out.println("数据" + (i + 1) + " " + ctx + " -> " + result);
        }
        check(totalHits == 2, "4 组数据应恰好命中 2 条规则，实际=" + totalHits);
        check(totalDiscount.compareTo(new BigDecimal("80")) == 0,
                "命中优惠合计应为 50+30=80，实际=" + totalDiscount);

        // 覆盖 And/IsNewCustomer/NotExpression 与表达式异常
        Condition newBig = new Condition(new BigDecimal("1500"), "服装", true);
        check(r1Expr.interpret(newBig), "新客金额 1500 应命中 And(>1000, 新客)");
        check(new NotExpression(new IsNewCustomer()).interpret(
                        new Condition(new BigDecimal("100"), "服装", false)),
                "NotExpression 应取反");
        check(r2Expr.interpret(new Condition(new BigDecimal("800"), "家电", false)),
                "家电 800 应命中 R2");
        check(!new AmountGreaterThan(new BigDecimal("1000")).interpret(
                        new Condition(new BigDecimal("1000"), "家电", false)),
                "金额大于应是严格 >，1000 不应命中 >1000");

        try {
            new AndExpression(null, r1Expr);
            throw new AssertionError("AndExpression null 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new OrExpression(r1Expr, null);
            throw new AssertionError("OrExpression null 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            RuleEngine.apply(Arrays.asList(new Rule("坏规则", null, BigDecimal.ONE)),
                    newBig);
            throw new AssertionError("null 表达式规则应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 15-1 促销规则表达式全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
