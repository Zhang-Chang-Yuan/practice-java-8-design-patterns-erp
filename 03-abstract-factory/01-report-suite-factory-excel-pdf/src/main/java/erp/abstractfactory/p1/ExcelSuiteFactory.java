package erp.abstractfactory.p1;

/** Excel 套件工厂：三件产品全部来自 Excel 族。 */
public class ExcelSuiteFactory implements ReportSuiteFactory {
    public Table createTable() {
        return new ExcelTable();
    }

    public Chart createChart() {
        return new ExcelChart();
    }

    public Style createStyle() {
        return new ExcelStyle();
    }

    public String suiteName() {
        return "EXCEL";
    }
}
