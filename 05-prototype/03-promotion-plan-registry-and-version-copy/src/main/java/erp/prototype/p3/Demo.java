package erp.prototype.p3;

import java.math.BigDecimal;
import java.time.LocalDate;

/** 促销方案注册表与版本复制验收演示。 */
public class Demo {
    public static void main(String[] args) {
        PrototypeRegistry registry = new PrototypeRegistry();
        registry.loadFromFile();
        check(registry.keys().toString().equals("[DOUBLE11, S618]"),
                "keys 应保持 CSV 中首次出现的顺序");

        PromotionPlan first = registry.create("DOUBLE11");
        check(first.getVersion() == 2, "create 返回的版本应为 2");
        check(first.getCode().contains("-COPY"), "create 返回 code 应包含 -COPY");
        check(first.getRules().size() == 3, "DOUBLE11 应有 3 条规则");

        BigDecimal originalAmount = first.getRules().get(0).getAmount();
        first.getRules().get(0).setAmount(new BigDecimal("999.00"));
        PromotionPlan fresh = registry.create("DOUBLE11");
        check(fresh != first, "每次 create 应返回不同对象");
        check(fresh.getRules() != first.getRules(), "规则 List 不应共享");
        check(fresh.getRules().get(0) != first.getRules().get(0), "规则对象不应共享");
        check(fresh.getRules().get(0).getAmount().compareTo(originalAmount) == 0,
                "修改克隆体规则不应污染注册表中的原模板");

        PromotionPlan v2 = registry.create("DOUBLE11");
        PromotionPlan v3 = v2.clone();
        check(v2.getVersion() == 2 && v3.getVersion() == 3,
                "连续克隆版本应为 2 和 3");
        check(!v2.getCode().equals(v3.getCode()), "连续克隆 code 不应冲突");

        PromotionPlan moved = registry.create("DOUBLE11");
        moved.setStart(LocalDate.of(2026, 12, 1));
        moved.setEnd(LocalDate.of(2026, 12, 31));
        check(moved.isActive(LocalDate.of(2026, 12, 1)), "start 当天应生效（闭区间）");
        check(moved.isActive(LocalDate.of(2026, 12, 31)), "end 当天应生效（闭区间）");
        check(moved.isActive(LocalDate.of(2026, 12, 15)), "区间内应生效");
        check(!moved.isActive(LocalDate.of(2026, 11, 20)), "区间外不应生效");

        try {
            registry.create("NO_SUCH_KEY");
            throw new AssertionError("不存在的 key 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("NO_SUCH_KEY")
                    && expected.getMessage().contains("DOUBLE11"),
                    "异常信息应包含请求 key 与候选 key");
        }

        System.out.println("--- 模板克隆 v2 ---\n" + v2);
        System.out.println("--- 连续克隆 v3 ---\n" + v3);
        System.out.println("--- 修改规则后的克隆体 ---\n" + first);
        System.out.println("--- 原模板的新克隆应未被污染 ---\n" + fresh);
        System.out.println("--- 改期到 12 月的方案 ---\n" + moved);
        System.out.println("[PASS] 05-3 促销方案注册表与版本复制全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
