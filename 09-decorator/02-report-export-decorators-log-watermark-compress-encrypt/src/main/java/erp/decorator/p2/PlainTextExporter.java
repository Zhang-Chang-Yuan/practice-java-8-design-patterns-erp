package erp.decorator.p2;

import java.nio.charset.StandardCharsets;

/** 基础导出：标题 + 每行逗号拼接，UTF-8 字节。 */
public class PlainTextExporter implements ReportExporter {
    public byte[] export(ReportData data) {
        if (data == null) {
            throw new IllegalArgumentException("ReportData 不能为空");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(data.getTitle()).append('\n');
        for (String[] row : data.getRows()) {
            for (int i = 0; i < row.length; i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(row[i] == null ? "" : row[i]);
            }
            sb.append('\n');
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    public String describe() {
        return "Plain";
    }
}
