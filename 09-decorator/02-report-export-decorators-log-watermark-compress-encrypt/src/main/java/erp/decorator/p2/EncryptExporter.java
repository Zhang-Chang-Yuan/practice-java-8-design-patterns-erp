package erp.decorator.p2;

import java.util.Base64;

/**
 * 加密装饰器：与 0x5A 异或后 Base64 编码。
 * 仅为演示装饰链，生产必须使用 AES-GCM 等标准认证加密。
 */
public class EncryptExporter extends AbstractExporterDecorator {
    private static final byte KEY = 0x5A;

    public EncryptExporter(ReportExporter delegate) {
        super(delegate);
    }

    public byte[] export(ReportData data) {
        byte[] input = delegate.export(data);
        byte[] xored = new byte[input.length];
        for (int i = 0; i < input.length; i++) {
            xored[i] = (byte) (input[i] ^ KEY);
        }
        return Base64.getEncoder().encode(xored);
    }

    public String describe() {
        return delegate.describe() + " -> Encrypt";
    }
}
