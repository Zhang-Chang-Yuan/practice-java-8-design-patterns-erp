package erp.bridge.p1;

import java.util.List;

/** CSV 渲染器：标题行 + 逗号分隔，字段按 CSV 规则转义。 */
public class CsvRenderer implements ReportRenderer {
    public String render(String title, List<String[]> rows) {
        if (rows == null) {
            throw new IllegalArgumentException("rows 不能为空");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("# ").append(title == null ? "" : title).append('\n');
        for (String[] row : rows) {
            if (row == null) {
                throw new IllegalArgumentException("row 不能为空");
            }
            for (int i = 0; i < row.length; i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(escape(row[i]));
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public String format() {
        return "CSV";
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }
        boolean needQuote = value.indexOf(',') >= 0 || value.indexOf('"') >= 0
                || value.indexOf('\n') >= 0 || value.indexOf('\r') >= 0;
        if (!needQuote) {
            return value;
        }
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
