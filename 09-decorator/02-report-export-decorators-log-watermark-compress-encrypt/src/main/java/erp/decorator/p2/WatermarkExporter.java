package erp.decorator.p2;

import java.nio.charset.StandardCharsets;

/** 水印装饰器：先取 delegate 输出，再在每个文本行末尾追加水印。 */
public class WatermarkExporter extends AbstractExporterDecorator {
    private static final String WATERMARK = "【内部资料】";

    public WatermarkExporter(ReportExporter delegate) {
        super(delegate);
    }

    public byte[] export(ReportData data) {
        byte[] raw = delegate.export(data);
        String text = new String(raw, StandardCharsets.UTF_8);
        String[] lines = text.split("\n", -1);
        StringBuilder sb = new StringBuilder(text.length() + lines.length * WATERMARK.length());
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];
            if (i == lines.length - 1 && line.isEmpty()) {
                continue; // 保留原有末尾换行，不额外多一行空水印
            }
            sb.append(line).append(WATERMARK).append('\n');
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    public String describe() {
        return delegate.describe() + " -> Watermark";
    }
}
