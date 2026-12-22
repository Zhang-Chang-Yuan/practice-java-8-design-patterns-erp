package erp.decorator.p2;

/**
 * 水印装饰器
 */
public class WatermarkExporter extends AbstractExporterDecorator {
    public WatermarkExporter(ReportExporter delegate) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public byte[] export(ReportData data) {
        // TODO: 先取 delegate 的输出，按行追加水印后返回（注意 UTF-8 编解码）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 拼 -> Watermark
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
