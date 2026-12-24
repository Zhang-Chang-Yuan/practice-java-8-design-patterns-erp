package erp.visitor.p2;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/** BOM 成本与清单导出双访问者验收演示。 */
public class Demo {
    public static void main(String[] args) {
        AssemblyNode root = new AssemblyNode("A", "整机A",
                new BigDecimal("100.00"), new BigDecimal("1"));
        AssemblyNode b = new AssemblyNode("B", "组件B",
                new BigDecimal("50.00"), new BigDecimal("2"));
        MaterialNode c = new MaterialNode("C", "零件C",
                new BigDecimal("10.00"), new BigDecimal("3"));
        MaterialNode d = new MaterialNode("D", "零件D",
                new BigDecimal("20.00"), new BigDecimal("1"));
        b.add(c);
        root.add(b).add(d);

        // 成本：A人工100*1=100；B人工50*2=100；C=10*3*2=60；D=20*1*1=20 => 280
        CostVisitor costVisitor = new CostVisitor();
        root.accept(costVisitor);
        check(costVisitor.getTotal().compareTo(new BigDecimal("280.00")) == 0,
                "总成本应为 280.00，实际=" + costVisitor.getTotal());
        check(costVisitor.isStackEmpty() && costVisitor.getStackDepth() == 0,
                "CostVisitor 访问结束后栈应为空，实际 depth=" + costVisitor.getStackDepth());
        System.out.println("[成本汇总] total=" + costVisitor.getTotal().toPlainString()
                + ", stackEmpty=" + costVisitor.isStackEmpty());

        ExportVisitor exportVisitor = new ExportVisitor();
        root.accept(exportVisitor);
        List<String> expectedLines = Arrays.asList(
                "L0 A 整机A 用量=1",
                "  L1 B 组件B 用量=2",
                "    L2 C 零件C 用量=3",
                "  L1 D 零件D 用量=1");
        check(exportVisitor.getLines().equals(expectedLines),
                "导出清单层级/内容不正确: " + exportVisitor.getLines());
        System.out.println("--- 导出清单 ---");
        for (String line : exportVisitor.getLines()) {
            System.out.println(line);
        }

        // 加分项：新增 ComplianceVisitor，不改任何 BOM 元素类
        AssemblyNode badRoot = new AssemblyNode("R", "不合规组件",
                new BigDecimal("1.00"), new BigDecimal("1"));
        MaterialNode forbidden = new MaterialNode("X-001", "禁用件",
                new BigDecimal("2.00"), new BigDecimal("1"));
        badRoot.add(forbidden);
        ComplianceVisitor compliance = new ComplianceVisitor();
        badRoot.accept(compliance);
        check(compliance.getViolations().size() == 1
                        && compliance.getViolations().get(0).contains("X-001"),
                "应检测出禁用物料 X-001: " + compliance.getViolations());
        System.out.println("[PASS] 新增 ComplianceVisitor 无需修改元素类: "
                + compliance.getViolations());

        try {
            new MaterialNode("M", "负价", new BigDecimal("-1"), BigDecimal.ONE);
            throw new AssertionError("负单价应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new AssemblyNode("A", "零用量", BigDecimal.ZERO, BigDecimal.ZERO);
            throw new AssertionError("0 用量应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            b.add(null);
            throw new AssertionError("null 子件应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 23-2 BOM 成本与清单导出双访问者全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
