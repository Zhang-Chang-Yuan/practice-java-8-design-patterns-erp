package erp.visitor.p1;

import java.util.ArrayList;
import java.util.List;

/** 报表元素统计（访问者模式）验收演示。 */
public class Demo {
    public static void main(String[] args) {
        TextBlock text1 = new TextBlock("文本1", "2026报表");       // 6 字符
        TextBlock text2 = new TextBlock("文本2", "销售汇总");        // 4 字符
        TableElement table1 = new TableElement("表格1", 2, 3);       // 6 单元格
        TableElement table2 = new TableElement("表格2", 4, 5);       // 20 单元格
        ChartElement chart1 = new ChartElement("图表1")
                .addSeries("销售额").addSeries("利润");               // 2 图元
        ChartElement chart2 = new ChartElement("图表2")
                .addSeries("华东").addSeries("华南").addSeries("华北"); // 3 图元

        List<ReportElement> elements = new ArrayList<ReportElement>();
        elements.add(text1);
        elements.add(text2);
        elements.add(table1);
        elements.add(table2);
        elements.add(chart1);
        elements.add(chart2);
        check(elements.size() == 6, "应构造 6 个元素（三类各 2 个）");

        StatisticsVisitor statistics = new StatisticsVisitor();
        for (ReportElement element : elements) {
            element.accept(statistics);
        }
        check(statistics.getElements() == 6, "元素数应为 6");
        check(statistics.getChars() == 10, "总字符数应为 6+4=10，实际="
                + statistics.getChars());
        check(statistics.getCells() == 26, "总单元格数应为 6+20=26，实际="
                + statistics.getCells());
        check(statistics.getSeriesCount() == 5, "总图元数应为 2+3=5，实际="
                + statistics.getSeriesCount());
        System.out.println("[统计结果] " + statistics.summary());

        // 加分项：新增 HtmlVisitor 不改任何元素类
        HtmlVisitor htmlVisitor = new HtmlVisitor();
        for (ReportElement element : elements) {
            element.accept(htmlVisitor);
        }
        String html = htmlVisitor.html();
        check(html.contains("<p class=\"text\"") && html.contains("2026报表")
                        && html.contains("<table") && html.contains("<div class=\"chart\""),
                "HtmlVisitor 应能访问三类元素: " + html);
        check(html.split("<table").length - 1 == 2
                        && html.split("<p class=\"text\"").length - 1 == 2
                        && html.split("<div class=\"chart\"").length - 1 == 2,
                "HTML 应输出三类元素各 2 个");
        System.out.println("[HTML 导出]\n" + html);

        // 边界/异常
        try {
            new TextBlock("", "x");
            throw new AssertionError("空名称应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new TableElement("bad", -1, 2);
            throw new AssertionError("负行列数应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new ChartElement("c").addSeries(" ");
            throw new AssertionError("空 series 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 23-1 报表元素统计全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
