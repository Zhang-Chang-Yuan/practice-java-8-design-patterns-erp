package erp.bridge.p3;

/** PDF 输出：支持 A4 与 A4_MULTI。 */
public class PdfPrinter implements Printer {
    public boolean support(String paperType) {
        return PaperType.A4.equals(paperType) || PaperType.A4_MULTI.equals(paperType);
    }

    public void print(String content) {
        System.out.println("[PDF] " + content);
    }

    public String name() {
        return "PDF";
    }
}
