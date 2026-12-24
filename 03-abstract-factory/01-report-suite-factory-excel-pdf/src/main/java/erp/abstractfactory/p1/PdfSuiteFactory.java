package erp.abstractfactory.p1;

/** PDF 套件工厂：三件产品全部来自 PDF 族。 */
public class PdfSuiteFactory implements ReportSuiteFactory {
    public Table createTable() {
        return new PdfTable();
    }

    public Chart createChart() {
        return new PdfChart();
    }

    public Style createStyle() {
        return new PdfStyle();
    }

    public String suiteName() {
        return "PDF";
    }
}
