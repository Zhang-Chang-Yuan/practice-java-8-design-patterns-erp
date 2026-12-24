package erp.factorymethod.p1;

/**
 * CSV 导出器具体工厂。
 */
public class CsvExporterFactory extends ExporterFactory {
    @Override
    protected Exporter createExporter() {
        return new CsvExporter();
    }
}
