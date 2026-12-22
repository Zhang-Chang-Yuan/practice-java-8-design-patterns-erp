package erp.bridge.p3;

/**
 * PDF 输出
 */
public class PdfPrinter implements Printer {
    public boolean support(String paperType) {
        // TODO: 支持 A4 与 A4_MULTI
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void print(String content) {
        // TODO: 打印 [PDF] 前缀
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 返回 PDF
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
