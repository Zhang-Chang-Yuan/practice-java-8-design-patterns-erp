package erp.abstractfactory.p1;

/**
 * 报表套件抽象工厂：一次创建一族相互配套的表格、图表、样式。
 */
public interface ReportSuiteFactory {
    Table createTable();

    Chart createChart();

    Style createStyle();

    /** 套件名，如 EXCEL / PDF。 */
    String suiteName();
}
