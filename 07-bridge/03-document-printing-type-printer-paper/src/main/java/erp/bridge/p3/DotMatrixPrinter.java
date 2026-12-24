package erp.bridge.p3;

/** 针式打印机：只支持 A4_MULTI 三联纸。 */
public class DotMatrixPrinter implements Printer {
    public boolean support(String paperType) {
        return PaperType.A4_MULTI.equals(paperType);
    }

    public void print(String content) {
        System.out.println("[DOT-MATRIX] " + content);
    }

    public String name() {
        return "针式打印机";
    }
}
