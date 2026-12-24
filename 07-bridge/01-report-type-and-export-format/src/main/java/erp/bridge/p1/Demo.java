package erp.bridge.p1;

import java.util.Arrays;
import java.util.List;

/** 报表类型 x 导出格式桥接验收演示。 */
public class Demo {
    public static void main(String[] args) {
        List<Report> reports = Arrays.<Report>asList(
                new SalesMonthlyReport(new CsvRenderer()),
                new InventoryTurnoverReport(new CsvRenderer()),
                new ArrearsAgingReport(new CsvRenderer()));

        int combinations = 0;
        for (Report report : reports) {
            String csvOutput = report.output();
            System.out.println("=== " + report.getClass().getSimpleName()
                    + " [" + report.currentFormat() + "] ===");
            System.out.println(csvOutput);

            report.setRenderer(new PdfRenderer());
            String pdfOutput = report.output();
            System.out.println("=== " + report.getClass().getSimpleName()
                    + " [" + report.currentFormat() + "] ===");
            System.out.println(pdfOutput);

            check(csvOutput.startsWith("# "), "CSV 输出应以标题行开头");
            check(pdfOutput.startsWith("%PDF-1.4"), "PDF 输出应以 %PDF-1.4 开头");
            check(!csvOutput.equals(pdfOutput), "同一报表切换 renderer 后输出应不同");
            combinations += 2;
        }
        check(combinations == 6, "应打印 3 种报表 x 2 种格式共 6 种组合");

        SalesMonthlyReport runtime = new SalesMonthlyReport(new CsvRenderer());
        String before = runtime.output();
        runtime.setRenderer(new PdfRenderer());
        check(!before.equals(runtime.output()), "运行期换 renderer 应立即生效");

        try {
            new SalesMonthlyReport(null);
            throw new AssertionError("null renderer 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            runtime.setRenderer(null);
            throw new AssertionError("setRenderer(null) 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 07-1 报表类型与导出格式桥接全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
