package erp.decorator.p2;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.zip.GZIPOutputStream;

/** GZIP 压缩装饰器。 */
public class CompressExporter extends AbstractExporterDecorator {
    public CompressExporter(ReportExporter delegate) {
        super(delegate);
    }

    public byte[] export(ReportData data) {
        byte[] input = delegate.export(data);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (GZIPOutputStream gzip = new GZIPOutputStream(out)) {
            gzip.write(input);
            gzip.finish();
        } catch (IOException e) {
            throw new UncheckedIOException("GZIP 压缩失败", e);
        }
        return out.toByteArray();
    }

    public String describe() {
        return delegate.describe() + " -> Gzip";
    }
}
