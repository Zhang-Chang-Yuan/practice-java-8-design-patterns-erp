package erp.decorator.p2;

/**
 * 装饰器基类
 */
public abstract class AbstractExporterDecorator implements ReportExporter {
    protected final ReportExporter delegate;

    protected AbstractExporterDecorator(ReportExporter delegate) {
        // TODO: 拒绝 null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public byte[] export(ReportData data) {
        // TODO: 默认转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 默认转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
