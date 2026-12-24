package erp.chain.p3;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

/** 折扣叠加责任链（配置驱动 + 互斥）验收演示。 */
public class Demo {
    public static void main(String[] args) {
        DiscountChainFactory factory = new DiscountChainFactory();
        List<String> rulesA = factory.rulesOf("PROMO_A");
        List<String> rulesB = factory.rulesOf("PROMO_B");
        check(rulesA.equals(Arrays.asList("MEMBER", "CATEGORY", "COUPON", "FULL_CUT")),
                "PROMO_A 规则顺序不正确: " + rulesA);
        check(rulesB.equals(Arrays.asList("MEMBER", "COUPON", "CATEGORY", "FULL_CUT")),
                "PROMO_B 规则顺序不正确: " + rulesB);

        DiscountContext ctxA = new DiscountContext(new BigDecimal("3000.00"), "家电", "V1");
        factory.build("PROMO_A").handle(ctxA);
        DiscountContext ctxB = new DiscountContext(new BigDecimal("3000.00"), "家电", "V1");
        factory.build("PROMO_B").handle(ctxB);
        System.out.println("PROMO_A: " + ctxA);
        System.out.println("PROMO_B: " + ctxB);

        check(containsSkipped(ctxA.getApplied(), "COUPON"), "PROMO_A 下 COUPON 应被跳过");
        check(!ctxA.hasApplied("COUPON"), "被跳过不能算已应用 COUPON");
        check(ctxB.hasApplied("COUPON"), "PROMO_B 下 COUPON 应生效");
        check(ctxB.getApplied().toString()
                        .equals("[MEMBER, COUPON, CATEGORY, FULL_CUT]"),
                "PROMO_B applied 顺序应为实际生效顺序: " + ctxB.getApplied());
        check(ctxA.getCurrent().compareTo(new BigDecimal("2565.00")) == 0,
                "PROMO_A 最终金额应为 2565.00，实际=" + ctxA.getCurrent());
        check(ctxB.getCurrent().compareTo(new BigDecimal("2320.00")) == 0,
                "PROMO_B 最终金额应为 2320.00，实际=" + ctxB.getCurrent());
        check(ctxA.getCurrent().compareTo(ctxB.getCurrent()) != 0,
                "两种配置顺序最终金额应不同");
        check(discountRate(ctxA).compareTo(new BigDecimal("0.30")) <= 0
                        && discountRate(ctxB).compareTo(new BigDecimal("0.30")) <= 0,
                "总折扣不得超过 30%");

        testCap();
        testUnknownRuleAndExceptions(factory, rulesA);
        System.out.println("[PASS] 13-3 折扣叠加链全部验收项通过");
    }

    private static void testCap() {
        // 1500 -> V3 85折=1275 -> 家电9折=1147.50 -> 满减100=1047.50
        // 累计折扣超过 30%，应截断到 1500*70%=1050.00
        DiscountContext ctx = new DiscountContext(new BigDecimal("1500.00"), "家电", "V3");
        DiscountHandler member = new MemberHandler("V3");
        DiscountHandler category = new CategoryHandler();
        DiscountHandler fullCut = new FullCutHandler();
        member.setNext(category);
        category.setNext(fullCut);
        member.handle(ctx);

        check(ctx.getCurrent().compareTo(new BigDecimal("1050.00")) == 0,
                "总折扣超过 30% 时应截断到 1050.00，实际=" + ctx.getCurrent());
        check(ctx.getApplied().get(ctx.getApplied().size() - 1).contains("已触顶"),
                "触顶时应记录 已触顶，applied=" + ctx.getApplied());
        check(discountRate(ctx).compareTo(new BigDecimal("0.30")) == 0,
                "触顶后折扣应恰好 30%");
        System.out.println("[PASS] 30% 折扣上限触顶: " + ctx);
    }

    private static void testUnknownRuleAndExceptions(DiscountChainFactory factory, List<String> rulesA) {
        Path temp = null;
        try {
            temp = Files.createTempFile(Paths.get("target"), "discount-bad-", ".csv");
            Files.write(temp, Arrays.asList("BAD_CFG,1,UNKNOWN_RULE"), StandardCharsets.UTF_8);
            DiscountChainFactory badFactory = new DiscountChainFactory(temp);
            try {
                badFactory.build("BAD_CFG");
                throw new AssertionError("未知规则应抛 IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                check(expected.getMessage().contains("UNKNOWN_RULE"),
                        "异常消息应包含未知规则名: " + expected.getMessage());
                System.out.println("[PASS] 未知规则异常: " + expected.getMessage());
            }
        } catch (IOException e) {
            throw new AssertionError("准备临时规则文件失败", e);
        } finally {
            if (temp != null) {
                try {
                    Files.deleteIfExists(temp);
                } catch (IOException ignored) {
                    // 清理失败不影响验收
                }
            }
        }

        try {
            factory.rulesOf("NO_SUCH_CONFIG");
            throw new AssertionError("不存在配置应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("NO_SUCH_CONFIG"), "异常应包含配置 key");
        }
        try {
            new DiscountContext(BigDecimal.ZERO, "家电", "V1");
            throw new AssertionError("原价 0 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new MemberHandler("V9");
            throw new AssertionError("未知会员等级应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            rulesA.add("HACK");
            throw new AssertionError("rulesOf 应返回不可修改列表");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
    }

    private static boolean containsSkipped(List<String> applied, String rule) {
        for (String item : applied) {
            if (item.startsWith(rule + "[SKIPPED:")) {
                return true;
            }
        }
        return false;
    }

    private static BigDecimal discountRate(DiscountContext ctx) {
        if (ctx.getOriginal().compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return ctx.getOriginal().subtract(ctx.getCurrent())
                .divide(ctx.getOriginal(), 4, RoundingMode.HALF_UP);
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
