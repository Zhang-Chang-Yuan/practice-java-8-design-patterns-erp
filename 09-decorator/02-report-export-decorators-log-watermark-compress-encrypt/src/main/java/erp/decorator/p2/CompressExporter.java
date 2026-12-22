package erp.decorator.p2;

import java.util.stream.*;

/**
 * GZIP 压缩装饰器
 */
public class CompressExporter extends AbstractExporterDecorator {
    public CompressExporter(ReportExporter delegate) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public byte[] export(ReportData data) {
        // TODO: 用 GZIPOutputStream 压缩 delegate 的输出
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 拼 -> Gzip
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
