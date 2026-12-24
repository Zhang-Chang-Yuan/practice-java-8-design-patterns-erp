package erp.bridge.p3;

/** 标签打印机：只支持 100x150 标签。 */
public class ZplLabelPrinter implements Printer {
    public boolean support(String paperType) {
        return PaperType.LABEL_100x150.equals(paperType);
    }

    public void print(String content) {
        System.out.println("[ZPL] " + content);
    }

    public String name() {
        return "标签机";
    }
}
