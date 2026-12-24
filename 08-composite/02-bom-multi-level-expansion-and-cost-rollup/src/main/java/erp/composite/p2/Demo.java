package erp.composite.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** BOM 多级展开与成本滚加验收演示。 */
public class Demo {
    public static void main(String[] args) {
        Material c = new Material("C", "原料 C", new BigDecimal("10.00"));
        Material d = new Material("D", "原料 D", new BigDecimal("20.00"));
        Assembly b = new Assembly("B", "半成品 B", new BigDecimal("5.00"));
        b.add(c, new BigDecimal("3"));
        b.add(d, new BigDecimal("1"));
        Assembly a = new Assembly("A", "成品 A", new BigDecimal("8.00"));
        a.add(b, new BigDecimal("2"));

        check(b.unitCost().compareTo(new BigDecimal("55.00")) == 0,
                "B 单位成本应为 C10*3 + D20*1 + 人工5 = 55.00，实际=" + b.unitCost());
        check(a.unitCost().compareTo(new BigDecimal("118.00")) == 0,
                "A 单位成本应为 B55*2 + 人工8 = 118.00，实际=" + a.unitCost());
        check(a.totalCost(new BigDecimal("2")).compareTo(new BigDecimal("236.00")) == 0,
                "A 数量 2 的总成本应为 236.00");
        System.out.println("成本算式: B=(10*3+20*1+5)=55.00; A=(55*2+8)=118.00");

        List<String> exploded = new ArrayList<String>();
        a.explode(0, BigDecimal.ONE, exploded);
        for (String line : exploded) {
            System.out.println(line);
        }
        List<String> expectedTree = new ArrayList<String>();
        expectedTree.add("A x1");
        expectedTree.add("  B x2");
        expectedTree.add("    C x6");
        expectedTree.add("    D x2");
        check(exploded.equals(expectedTree), "展开清单应匹配 A x1 / B x2 / C x6 / D x2");

        try {
            b.add(new Material("E", "原料 E", BigDecimal.ONE), BigDecimal.ZERO);
            throw new AssertionError("qty=0 应被拒绝");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("qty"), "异常信息应提示 qty");
        }
        try {
            b.add(null, BigDecimal.ONE);
            throw new AssertionError("null 子件应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            c.totalCost(new BigDecimal("-1"));
            throw new AssertionError("负数量应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 08-2 BOM 多级展开与成本滚加全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
