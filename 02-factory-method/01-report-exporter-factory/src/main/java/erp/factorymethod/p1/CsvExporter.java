package erp.factorymethod.p1;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * CSV 导出器（UTF-8 + BOM）。字段中的逗号、双引号、换行按 CSV 规则转义。
 */
public class CsvExporter implements Exporter {
    private static final String FORMAT = "csv";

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
            // U+FEFF 经 UTF-8 编码后即 EF BB BF，Excel 据此识别 UTF-8 中文
            writer.write('\uFEFF');
            for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
                String[] row = rows.get(rowIndex);
                if (row == null) {
                    throw new IllegalArgumentException("第 " + (rowIndex + 1) + " 行数据为 null");
                }
                StringBuilder line = new StringBuilder();
                for (int i = 0; i < row.length; i++) {
                    if (i > 0) {
                        line.append(',');
                    }
                    line.append(escapeCsvField(row[i]));
                }
                line.append('\n');
                writer.write(line.toString());
            }
        }
    }

    private static String escapeCsvField(String value) {
        if (value == null) {
            return "";
        }
        boolean needQuote = value.indexOf(',') >= 0
                || value.indexOf('"') >= 0
                || value.indexOf('\n') >= 0
                || value.indexOf('\r') >= 0;
        if (!needQuote) {
            return value;
        }
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
