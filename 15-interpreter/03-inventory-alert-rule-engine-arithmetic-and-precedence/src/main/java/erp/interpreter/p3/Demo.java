package erp.interpreter.p3;

import java.math.BigDecimal;

/** 库存预警规则引擎（算术 + 优先级）验收演示。 */
public class Demo {
    public static void main(String[] args) {
        RuleParser parser = new RuleParser();
        String rule1Text = "available < safetyStock * 1.2 + pendingOut";
        String rule2Text = "daysOfSupply < 7 and turnover < 2";
        Node rule1 = parser.parse(rule1Text);
        Node rule2 = parser.parse(rule2Text);

        Context wh1 = context("50", "40", "5", "10", "1.5");
        Context wh2 = context("100", "80", "10", "5", "1.2");
        Context wh3 = context("200", "100", "10", "20", "3");

        boolean[][] expected = {
                {true, false, true},
                {true, true, true},
                {false, false, false}
        };
        Context[] contexts = {wh1, wh2, wh3};
        String[] names = {"WH01", "WH02", "WH03"};
        for (int i = 0; i < contexts.length; i++) {
            boolean r1 = evalBool(rule1, contexts[i], rule1Text);
            boolean r2 = evalBool(rule2, contexts[i], rule2Text);
            boolean alert = r1 || r2;
            System.out.println(names[i] + ": rule1=" + r1 + ", rule2=" + r2
                    + ", 是否预警=" + alert);
            check(r1 == expected[i][0], names[i] + " rule1 结果不正确");
            check(r2 == expected[i][1], names[i] + " rule2 结果不正确");
            check(alert == expected[i][2], names[i] + " 预警结果不正确");
        }
        System.out.println("规则1解析: " + rule1);
        System.out.println("规则2解析: " + rule2);

        testPrecedence(parser);
        testErrors(parser, rule1, wh1, rule1Text);
        System.out.println("[PASS] 15-3 库存预警规则引擎全部验收项通过");
    }

    private static void testPrecedence(RuleParser parser) {
        Node withoutParens = parser.parse("a + b * 2");
        Node withParens = parser.parse("(a + b) * 2");
        Context ctx = new Context();
        ctx.put("a", new BigDecimal("3"));
        ctx.put("b", new BigDecimal("4"));
        BigDecimal v1 = withoutParens.number(ctx);
        BigDecimal v2 = withParens.number(ctx);
        check(v1.compareTo(new BigDecimal("11")) == 0,
                "a + b * 2 应为 11，实际=" + v1);
        check(v2.compareTo(new BigDecimal("14")) == 0,
                "(a + b) * 2 应为 14，实际=" + v2);
        check(v1.compareTo(v2) != 0, "括号应改变运算结果");
        System.out.println("[PASS] 括号改变优先级: " + withoutParens + "=" + v1
                + "，而 " + withParens + "=" + v2);
    }

    private static void testErrors(RuleParser parser, Node rule1, Context wh1, String rule1Text) {
        // 除零：异常消息包含原始完整表达式
        String zeroExpr = "available / (pendingOut - pendingOut)";
        Node zeroNode = parser.parse(zeroExpr);
        Context zeroCtx = context("100", "50", "10", "5", "1");
        zeroCtx.setExpression(zeroExpr);
        try {
            zeroNode.number(zeroCtx);
            throw new AssertionError("除零应抛 ArithmeticException");
        } catch (ArithmeticException expected) {
            check(expected.getMessage().contains(zeroExpr),
                    "除零异常应包含原表达式，实际=" + expected.getMessage());
            System.out.println("[PASS] 除零异常: " + expected.getMessage());
        }

        // 未知变量
        Node unknown = parser.parse("missingVar < 10");
        Context uctx = new Context();
        uctx.setExpression("missingVar < 10");
        try {
            unknown.bool(uctx);
            throw new AssertionError("未知变量应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("missingVar"),
                    "未知变量异常应包含变量名: " + expected.getMessage());
        }

        // 类型不符
        try {
            rule1.number(wh1);
            throw new AssertionError("比较节点 number() 应抛 UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        try {
            new NumberNode(BigDecimal.ONE).bool(wh1);
            throw new AssertionError("数字节点 bool() 应抛 UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }

        // 非法表达式
        try {
            parser.parse("1 + ");
            throw new AssertionError("不完整表达式应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("表达式解析失败")
                    && expected.getMessage().contains("token#"), "错误应包含位置/token");
        }
        try {
            parser.parse("(1 + 2");
            throw new AssertionError("缺右括号应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("右括号"), "错误应说明缺少右括号");
        }
        try {
            parser.parse("1 @ 2");
            throw new AssertionError("非法字符应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("位置"), "错误应包含字符位置");
        }
        System.out.println("[PASS] 未知变量、类型不符与非法表达式异常分支");
    }

    private static boolean evalBool(Node node, Context ctx, String expr) {
        ctx.setExpression(expr);
        return node.bool(ctx);
    }

    private static Context context(String available, String safetyStock, String pendingOut,
                                   String daysOfSupply, String turnover) {
        Context ctx = new Context();
        ctx.put("available", new BigDecimal(available));
        ctx.put("safetyStock", new BigDecimal(safetyStock));
        ctx.put("pendingOut", new BigDecimal(pendingOut));
        ctx.put("daysOfSupply", new BigDecimal(daysOfSupply));
        ctx.put("turnover", new BigDecimal(turnover));
        return ctx;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
