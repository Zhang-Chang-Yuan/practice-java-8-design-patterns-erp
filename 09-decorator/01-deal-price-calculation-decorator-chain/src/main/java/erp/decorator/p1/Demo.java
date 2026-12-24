package erp.decorator.p1;

import java.math.BigDecimal;

/** 成交价计算装饰链验收演示。 */
public class Demo {
    public static void main(String[] args) {
        OrderContext ctx = new OrderContext();
        ctx.setMemberLevel("V1");
        ctx.addLine(new OrderLine("M001", new BigDecimal("2"), new BigDecimal("500.00")));
        ctx.addLine(new OrderLine("M002", new BigDecimal("2"), new BigDecimal("250.00")));
        String before = ctx.toString();

        PriceCalculator base = new BasePriceCalculator();

        // 顺序一：原价 -> 会员95折 -> 满减 -> 增值税
        PriceCalculator taxOutside = new TaxDecorator(
                new FullCutDecorator(new MemberDiscountDecorator(base)));
        BigDecimal resultOutside = taxOutside.calc(ctx);
        String descOutside = taxOutside.describe();
        check(resultOutside.compareTo(new BigDecimal("1497.25")) == 0,
                "税在外结果应为 1497.25，实际=" + resultOutside);
        check("原价 -> 会员95折 -> 满减 -> 增值税13%".equals(descOutside),
                "税在外链路描述不正确: " + descOutside);

        // 顺序二：原价 -> 会员95折 -> 增值税 -> 满减
        PriceCalculator fullCutOutside = new FullCutDecorator(
                new TaxDecorator(new MemberDiscountDecorator(base)));
        BigDecimal resultInside = fullCutOutside.calc(ctx);
        String descInside = fullCutOutside.describe();
        check(resultInside.compareTo(new BigDecimal("1510.25")) == 0,
                "税在内结果应为 1510.25，实际=" + resultInside);
        check("原价 -> 会员95折 -> 增值税13% -> 满减".equals(descInside),
                "税在内链路描述不正确: " + descInside);
        check(resultOutside.compareTo(resultInside) != 0, "两种叠加顺序结果应不同");

        System.out.println("税在外: " + resultOutside + " | " + descOutside);
        System.out.println("税在内: " + resultInside + " | " + descInside);
        check(before.equals(ctx.toString()), "装饰器链路不得修改入参 OrderContext");

        // 单独测试 MemberDiscountDecorator，无需构造整条链
        PriceCalculator fixed = fixedCalculator(new BigDecimal("1000.00"), "固定价");
        MemberDiscountDecorator memberOnly = new MemberDiscountDecorator(fixed);
        OrderContext v2 = new OrderContext();
        v2.setMemberLevel("V2");
        BigDecimal memberResult = memberOnly.calc(v2);
        check(memberResult.compareTo(new BigDecimal("900.00")) == 0,
                "V2 会员单独测试应为 900.00");
        check("固定价 -> 会员9折".equals(memberOnly.describe()), "会员链描述应反映等级");

        // 满减封顶 3 次、不能减成负数
        FullCutDecorator cut5000 = new FullCutDecorator(
                fixedCalculator(new BigDecimal("5000.00"), "固定5000"));
        check(cut5000.calc(ctx).compareTo(new BigDecimal("4700.00")) == 0,
                "5000 最多减 3 次应为 4700.00");
        FullCutDecorator cut100 = new FullCutDecorator(
                fixedCalculator(new BigDecimal("100.00"), "固定100"));
        check(cut100.calc(ctx).compareTo(new BigDecimal("100.00")) == 0,
                "不足 1000 不应满减，也不能减成负数");

        // 异常分支
        OrderContext badLevel = new OrderContext();
        badLevel.setMemberLevel("V9");
        try {
            memberOnly.calc(badLevel);
            throw new AssertionError("未知会员等级应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("V9"), "异常应包含未知等级");
        }
        try {
            new MemberDiscountDecorator(null);
            throw new AssertionError("null delegate 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 09-1 成交价计算装饰链全部验收项通过");
    }

    private static PriceCalculator fixedCalculator(final BigDecimal value, final String label) {
        return new PriceCalculator() {
            public BigDecimal calc(OrderContext ctx) {
                return value;
            }

            public String describe() {
                return label;
            }
        };
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
