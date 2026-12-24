package erp.factorymethod.p1;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * 伪 PDF 导出器：输出以 %PDF-1.4 开头的 UTF-8 文本，重点演示产品多态。
 */
public class PdfExporter implements Exporter {
    private static final String FORMAT = "pdf";

    public String format() {
        return FORMAT;
    }

    public void export(List<String[]> rows, Path target) throws IOException {
        if (rows == null) {
            throw new IllegalArgumentException("rows 不能为空");
        }
        if (target == null) {
            throw new IllegalArgumentException("target 不能为空");
        }

        try (BufferedWriter writer = Files.newBufferedWriter(target, StandardCharsets.UTF_8)) {
            writer.write("%PDF-1.4\n");
            writer.write("% ERP pseudo PDF report\n");
            for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
                String[] row = rows.get(rowIndex);
                if (row == null) {
                    throw new IllegalArgumentException("第 " + (rowIndex + 1) + " 行数据为 null");
                }
                StringBuilder line = new StringBuilder();
                for (int i = 0; i < row.length; i++) {
                    if (i > 0) {
                        line.append(" | ");
                    }
                    line.append(sanitize(row[i]));
                }
                line.append('\n');
                writer.write(line.toString());
            }
            writer.write("%%EOF\n");
        }
    }

    private static String sanitize(String value) {
        if (value == null) {
            return "";
        }
        return value.replace('\r', ' ').replace('\n', ' ');
    }
}
