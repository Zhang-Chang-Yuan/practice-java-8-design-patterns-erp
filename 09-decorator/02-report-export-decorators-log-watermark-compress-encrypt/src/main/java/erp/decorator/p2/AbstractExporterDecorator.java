package erp.decorator.p2;

/** 导出装饰器基类。 */
public abstract class AbstractExporterDecorator implements ReportExporter {
    protected final ReportExporter delegate;

    protected AbstractExporterDecorator(ReportExporter delegate) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate 不能为空");
        }
        this.delegate = delegate;
    }

    public byte[] export(ReportData data) {
        return delegate.export(data);
    }

    public String describe() {
        return delegate.describe();
    }
}
