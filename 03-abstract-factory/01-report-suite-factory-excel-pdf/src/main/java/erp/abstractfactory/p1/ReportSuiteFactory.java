package erp.abstractfactory.p1;

/**
 * 报表套件工厂（一族）
 */
public interface ReportSuiteFactory {
    /** TODO: 创建表格 */
    Table createTable();

    /** TODO: 创建图表 */
    Chart createChart();

    /** TODO: 创建样式 */
    Style createStyle();

    /** TODO: 套件名，如 EXCEL */
    String suiteName();
}
