package erp.decorator.p2;

/**
 * 加密装饰器（XOR + Base64）
 */
public class EncryptExporter extends AbstractExporterDecorator {
    public EncryptExporter(ReportExporter delegate) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public byte[] export(ReportData data) {
        // TODO: 与 0x5A 异或后 Base64 编码
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 拼 -> Encrypt
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
