package erp.abstractfactory.p1;

/** Excel 样式实现。 */
public class ExcelStyle implements Style {
    public String font() {
        return "Calibri";
    }

    public String border() {
        return "thin-grid";
    }
}
