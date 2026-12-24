package erp.factorymethod.p1;

/**
 * PDF 导出器具体工厂。
 */
public class PdfExporterFactory extends ExporterFactory {
    @Override
    protected Exporter createExporter() {
        return new PdfExporter();
    }
}
