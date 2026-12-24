package erp.bridge.p1;

import java.util.List;

/** PDF 渲染器（伪 PDF 文本，重点演示桥接后的可替换输出）。 */
public class PdfRenderer implements ReportRenderer {
    public String render(String title, List<String[]> rows) {
        if (rows == null) {
            throw new IllegalArgumentException("rows 不能为空");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("%PDF-1.4\n");
        sb.append("Title: ").append(title == null ? "" : title).append('\n');
        for (String[] row : rows) {
            if (row == null) {
                throw new IllegalArgumentException("row 不能为空");
            }
            sb.append('[');
            for (int i = 0; i < row.length; i++) {
                if (i > 0) {
                    sb.append(" | ");
                }
                sb.append(row[i] == null ? "" : row[i].replace('\n', ' '));
            }
            sb.append("]\n");
        }
        sb.append("%%EOF\n");
        return sb.toString();
    }

    public String format() {
        return "PDF";
    }
}
