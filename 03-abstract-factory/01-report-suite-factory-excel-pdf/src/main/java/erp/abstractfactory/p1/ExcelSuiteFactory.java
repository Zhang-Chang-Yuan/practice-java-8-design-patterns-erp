package erp.abstractfactory.p1;

/**
 * Excel 套件工厂
 */
public class ExcelSuiteFactory implements ReportSuiteFactory {
    public Table createTable() {
        // TODO: 返回 ExcelTable
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Chart createChart() {
        // TODO: 返回 ExcelChart
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Style createStyle() {
        // TODO: 返回你写的 ExcelStyle
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String suiteName() {
        // TODO: 返回 EXCEL
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
