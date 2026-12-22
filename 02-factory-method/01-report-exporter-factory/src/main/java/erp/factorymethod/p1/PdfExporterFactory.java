package erp.factorymethod.p1;

/**
 * PDF 工厂（产品由你实现）
 */
public class PdfExporterFactory extends ExporterFactory {
    protected Exporter createExporter() {
        // TODO: 返回你自己写的 PdfExporter；不需要真 PDF 二进制
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
