package erp.strategy.p3;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

/** 运费计算策略（参数化 + 配置驱动）验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        FreightStrategyRegistry registry = new FreightStrategyRegistry();
        registry.load();
        FreightCalculator calculator = new FreightCalculator(registry);
        System.out.println("已加载承运商: " + registry.carriers());

        FreightContext light = new FreightContext(new BigDecimal("0.5"),
                10, 10, 10, new BigDecimal("50.00"), false);
        FreightContext heavy = new FreightContext(new BigDecimal("30"),
                60, 50, 40, new BigDecimal("50.00"), false);
        check(heavy.volumetricWeight().compareTo(new BigDecimal("20.000")) == 0,
                "60×50×40 体积重应为 20.000kg，实际=" + heavy.volumetricWeight());

        BigDecimal sfLight = calculator.shippingFee("SF", light);
        BigDecimal jdLight = calculator.shippingFee("JD", light);
        BigDecimal dblLight = calculator.shippingFee("DBL", light);
        check(sfLight.compareTo(new BigDecimal("8.00")) == 0,
                "SF 0.5kg 应为 8.00，实际=" + sfLight);
        check(jdLight.compareTo(new BigDecimal("4.50")) == 0,
                "JD 0.5kg 应为 4.50，实际=" + jdLight);
        check(dblLight.compareTo(new BigDecimal("10.00")) == 0,
                "DBL 0.5kg 应为 10.00，实际=" + dblLight);
        check(!sfLight.equals(jdLight) && !jdLight.equals(dblLight)
                        && !sfLight.equals(dblLight),
                "轻小件三种承运商运费应不同");
        System.out.println("轻小件 0.5kg: SF=" + sfLight + ", JD=" + jdLight
                + ", DBL=" + dblLight);

        BigDecimal sfHeavy = calculator.shippingFee("SF", heavy);
        BigDecimal jdHeavy = calculator.shippingFee("JD", heavy);
        BigDecimal dblHeavy = calculator.shippingFee("DBL", heavy);
        check(sfHeavy.compareTo(new BigDecimal("95.00")) == 0,
                "SF 30kg 应为 8+(30-1)*3=95.00，实际=" + sfHeavy);
        check(jdHeavy.compareTo(new BigDecimal("135.00")) == 0,
                "JD 30kg 体积重20、实重30，max=30，运费=30*4.5=135.00，实际=" + jdHeavy);
        check(dblHeavy.compareTo(new BigDecimal("126.00")) == 0,
                "DBL 30kg 应为 10+ceil(29/0.5)*2=126.00，实际=" + dblHeavy);
        System.out.println("重大件 30kg(体积重20.000): SF=" + sfHeavy
                + ", JD=" + jdHeavy + ", DBL=" + dblHeavy
                + "（VolumetricStrategy 取 max(实重,体积重)=30）");

        // 补充验证体积重真正大于实重时按体积重计费：5kg，60×50×40 -> 体积重20kg
        FreightContext bulkyLight = new FreightContext(new BigDecimal("5"),
                60, 50, 40, new BigDecimal("50.00"), false);
        BigDecimal bulkyFee = calculator.shippingFee("JD", bulkyLight);
        check(bulkyFee.compareTo(new BigDecimal("90.00")) == 0,
                "5kg 泡货体积重20应取20*4.5=90.00，实际=" + bulkyFee);
        System.out.println("[PASS] 泡货 5kg 体积重20kg > 实重5kg，JD 按体积重计费="
                + bulkyFee);

        // 包邮：满 99 或 VIP
        FreightContext freeAmount = new FreightContext(new BigDecimal("30"),
                60, 50, 40, new BigDecimal("99.00"), false);
        FreightContext freeVip = new FreightContext(new BigDecimal("30"),
                60, 50, 40, new BigDecimal("10.00"), true);
        check(calculator.isFree(freeAmount) && calculator.isFree(freeVip),
                "满 99 或 VIP 应包邮");
        check(calculator.shippingFee("SF", freeAmount).compareTo(BigDecimal.ZERO) == 0
                        && calculator.shippingFee("DBL", freeVip).compareTo(BigDecimal.ZERO) == 0,
                "包邮时运费应为 0.00");
        System.out.println("[PASS] 满 99 或 VIP 运费=0.00");

        // 未知承运商
        try {
            calculator.shippingFee("UNKNOWN", light);
            throw new AssertionError("未知承运商应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("UNKNOWN")
                            && expected.getMessage().contains("SF")
                            && expected.getMessage().contains("DBL"),
                    "异常应列出支持承运商: " + expected.getMessage());
            System.out.println("[捕获] " + expected.getMessage());
        }

        testUnknownStrategyCode();
        testNewCarrierOnlyCsv();
        testValidation(calculator);
        System.out.println("[PASS] 21-3 运费计算策略全部验收项通过");
    }

    private static void testUnknownStrategyCode() throws Exception {
        Path temp = Paths.get("target", "freight-bad-demo.csv");
        Files.createDirectories(temp.toAbsolutePath().getParent());
        Files.write(temp, Arrays.asList("XX,UNKNOWN_CODE,1.00,"), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        try {
            FreightStrategyRegistry bad = new FreightStrategyRegistry(temp);
            bad.load();
            throw new AssertionError("未知 strategyCode 应在 load 阶段抛异常");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("UNKNOWN_CODE"),
                    "异常应包含未知 strategyCode: " + expected.getMessage());
            System.out.println("[加载校验] " + expected.getMessage());
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private static void testNewCarrierOnlyCsv() throws Exception {
        Path temp = Paths.get("target", "freight-new-carrier-demo.csv");
        Files.createDirectories(temp.toAbsolutePath().getParent());
        Files.write(temp, Arrays.asList("ZTO,WEIGHT_TIER,8.00,3.00"), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        try {
            FreightStrategyRegistry newRegistry = new FreightStrategyRegistry(temp);
            newRegistry.load();
            FreightCalculator newCalculator = new FreightCalculator(newRegistry);
            FreightContext light = new FreightContext(new BigDecimal("0.5"),
                    10, 10, 10, new BigDecimal("50.00"), false);
            BigDecimal fee = newCalculator.shippingFee("ZTO", light);
            check(fee.compareTo(new BigDecimal("8.00")) == 0,
                    "新增承运商 ZTO 应复用 WEIGHT_TIER 策略");
            System.out.println("[PASS] 仅改 CSV 新增承运商 ZTO，运费=" + fee);
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private static void testValidation(FreightCalculator calculator) {
        try {
            new FreightContext(null, 1, 1, 1, BigDecimal.TEN, false);
            throw new AssertionError("null 重量应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new WeightTierStrategy(null, BigDecimal.ONE);
            throw new AssertionError("null 参数应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new FreightCalculator(null);
            throw new AssertionError("null registry 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            calculator.shippingFee("SF", null);
            throw new AssertionError("null ctx 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
