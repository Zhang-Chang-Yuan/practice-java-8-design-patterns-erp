package erp.abstractfactory.p1;

/**
 * 报表构建客户端：只依赖抽象工厂和三个抽象产品。
 * 不出现任何具体产品类名、new 具体产品或 instanceof 判断。
 */
public class ReportBuilder {
    private final ReportSuiteFactory factory;

    public ReportBuilder(ReportSuiteFactory factory) {
        if (factory == null) {
            throw new IllegalArgumentException("ReportSuiteFactory 不能为空");
        }
        this.factory = factory;
    }

    /**
     * 从同一个工厂取三件套并依次渲染，返回本次构建摘要。
     */
    public String build(String title, String[][] data, int[] series) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("报表标题不能为空");
        }
        if (data == null) {
            throw new IllegalArgumentException("报表数据不能为空");
        }
        if (series == null) {
            throw new IllegalArgumentException("图表序列不能为空");
        }
        Style style = factory.createStyle();
        Table table = factory.createTable();
        Chart chart = factory.createChart();
        if (style == null || table == null || chart == null) {
            throw new IllegalStateException("抽象工厂返回了 null 产品");
        }

        table.render(data);
        chart.draw(title.trim(), series);
        return "suite=" + factory.suiteName()
                + ", font=" + style.font()
                + ", border=" + style.border()
                + ", rows=" + data.length
                + ", points=" + series.length;
    }

    public String suiteName() {
        return factory.suiteName();
    }
}
