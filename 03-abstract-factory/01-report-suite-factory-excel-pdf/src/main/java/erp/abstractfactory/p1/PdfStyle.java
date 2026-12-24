package erp.abstractfactory.p1;

/** PDF 样式实现。 */
public class PdfStyle implements Style {
    public String font() {
        return "Helvetica";
    }

    public String border() {
        return "none";
    }
}
