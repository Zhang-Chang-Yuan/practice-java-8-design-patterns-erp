package erp.decorator.p2;

/**
 * 日志装饰器
 */
public class LoggingExporter extends AbstractExporterDecorator {
    public LoggingExporter(ReportExporter delegate) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public byte[] export(ReportData data) {
        // TODO: 记录耗时(ms)与字节数，原样返回
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 拼 -> Log
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
