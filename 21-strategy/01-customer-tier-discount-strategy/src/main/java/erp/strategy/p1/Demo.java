package erp.strategy.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

/** 客户等级折扣策略验收演示。 */
public class Demo {
    public static void main(String[] args) {
        StrategySelector selector = new StrategySelector();
        List<String> levels = Arrays.asList("V0", "V1", "V2", "V3");
        BigDecimal base = new BigDecimal("1000.00");

        System.out.println("等级 | 平时策略/金额 | 大促策略/金额");
        int combinations = 0;
        for (String level : levels) {
            DiscountStrategy normal = selector.of(level);
            DiscountStrategy promotion = new PromotionStrategy(normal);

            PriceEngine normalEngine = new PriceEngine(normal);
            PriceEngine promotionEngine = new PriceEngine(promotion);
            BigDecimal normalPrice = normalEngine.checkout(base);
            BigDecimal promoPrice = promotionEngine.checkout(base);
            combinations += 2;

            check(normalPrice.scale() == 2 && promoPrice.scale() == 2,
                    "金额应保留 2 位小数");
            System.out.println(level + " | " + normal.name() + "="
                    + normalPrice.toPlainString() + " | " + promotion.name() + "="
                    + promoPrice.toPlainString());
        }
        check(combinations == 8, "应输出 4 等级 × 平时/大促 = 8 个金额");

        PriceEngine v1 = new PriceEngine(selector.of("V1"));
        check(v1.checkout(base).compareTo(new BigDecimal("980.00")) == 0,
                "V1 1000 元应打 98 折为 980.00");
        PriceEngine v3 = new PriceEngine(selector.of("V3"));
        check(v3.checkout(base).compareTo(new BigDecimal("900.00")) == 0,
                "V3 1000 元应打 90 折为 900.00");

        PriceEngine v3Promo = new PriceEngine(new PromotionStrategy(selector.of("V3")));
        check(v3Promo.checkout(base).compareTo(new BigDecimal("855.00")) == 0,
                "大促 V3 1000 元应 900*0.95=855.00，实际=" + v3Promo.checkout(base));
        check(new PriceEngine(new PromotionStrategy(selector.of("V0")))
                        .checkout(base).compareTo(new BigDecimal("950.00")) == 0,
                "大促 V0 也应叠加 95 折为 950.00");

        // 运行期切换策略立即生效
        BigDecimal beforeSwitch = v1.checkout(base);
        v1.setStrategy(new PromotionStrategy(selector.of("V1")));
        BigDecimal afterSwitch = v1.checkout(base);
        check(beforeSwitch.compareTo(afterSwitch) != 0,
                "setStrategy 后结果应立即变化");
        check(afterSwitch.compareTo(new BigDecimal("931.00")) == 0,
                "V1 大促应为 980*0.95=931.00，实际=" + afterSwitch);
        System.out.println("setStrategy 切换: " + beforeSwitch + " -> " + afterSwitch);

        // HALF_UP 验证：100.05 * 0.90 = 90.045 -> 90.05
        BigDecimal rounding = new PriceEngine(selector.of("V3"))
                .checkout(new BigDecimal("100.05"));
        check(rounding.compareTo(new BigDecimal("90.05")) == 0
                        && rounding.scale() == 2,
                "应使用 HALF_UP 且保留 2 位，实际=" + rounding);

        // 未知等级
        try {
            selector.of("V9");
            throw new AssertionError("未知等级应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("V0")
                            && expected.getMessage().contains("V3"),
                    "异常应列出支持等级: " + expected.getMessage());
            System.out.println("[捕获] " + expected.getMessage());
        }
        try {
            new PriceEngine(null);
            throw new AssertionError("null 策略应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new PriceEngine(selector.of("V1")).setStrategy(null);
            throw new AssertionError("setStrategy(null) 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 21-1 客户等级折扣策略全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
