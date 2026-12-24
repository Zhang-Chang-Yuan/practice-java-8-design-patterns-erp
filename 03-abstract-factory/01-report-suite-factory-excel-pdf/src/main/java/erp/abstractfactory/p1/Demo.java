package erp.abstractfactory.p1;

import java.util.Arrays;

/** 报表套件抽象工厂验收演示。 */
public class Demo {
    public static void main(String[] args) {
        String[][] data = {
                {"月份", "销售额"},
                {"2026-10", "120000.00"},
                {"2026-11", "135000.00"}
        };
        int[] series = {3, 5, 2, 7};

        ReportSuiteFactory excelFactory = new ExcelSuiteFactory();
        ReportSuiteFactory pdfFactory = new PdfSuiteFactory();

        System.out.println("Excel 族产品: " + productClasses(excelFactory));
        System.out.println("PDF 族产品: " + productClasses(pdfFactory));

        ReportBuilder excelBuilder = new ReportBuilder(excelFactory);
        String excelSummary = excelBuilder.build("销售月报-Excel", data, series);
        ReportBuilder pdfBuilder = new ReportBuilder(pdfFactory);
        String pdfSummary = pdfBuilder.build("销售月报-PDF", data, series);

        check(!"EXCEL".equals(pdfBuilder.suiteName()), "两个构建器不应是同一族");
        check(excelSummary.contains("Calibri") && excelSummary.contains("thin-grid"),
                "Excel 摘要应体现 Excel 样式");
        check(pdfSummary.contains("Helvetica") && pdfSummary.contains("none"),
                "PDF 摘要应体现 PDF 样式");
        check(!excelSummary.equals(pdfSummary), "两族输出摘要应不同");
        System.out.println("Excel 摘要: " + excelSummary);
        System.out.println("PDF 摘要: " + pdfSummary);

        testInvalidArguments();
        System.out.println("[PASS] 03-1 报表套件工厂全部验收项通过");
    }

    private static String productClasses(ReportSuiteFactory factory) {
        return factory.createTable().getClass().getSimpleName() + ", "
                + factory.createChart().getClass().getSimpleName() + ", "
                + factory.createStyle().getClass().getSimpleName();
    }

    private static void testInvalidArguments() {
        try {
            new ReportBuilder(null);
            throw new AssertionError("null 工厂应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        ReportBuilder builder = new ReportBuilder(new ExcelSuiteFactory());
        try {
            builder.build(" ", new String[0][0], new int[0]);
            throw new AssertionError("空标题应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("标题"), "异常信息应提示标题");
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
