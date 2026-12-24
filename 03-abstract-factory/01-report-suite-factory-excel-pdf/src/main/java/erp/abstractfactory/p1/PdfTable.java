package erp.abstractfactory.p1;

/** PDF 表格实现：纯文本定界输出。 */
public class PdfTable implements Table {
    public void render(String[][] data) {
        if (data == null) {
            throw new IllegalArgumentException("data 不能为空");
        }
        System.out.println("[PDF-TABLE] ===== 固定版式表格 =====");
        for (String[] row : data) {
            if (row == null) {
                throw new IllegalArgumentException("表格行不能为空");
            }
            StringBuilder line = new StringBuilder();
            for (int i = 0; i < row.length; i++) {
                if (i > 0) {
                    line.append(" || ");
                }
                line.append(row[i] == null ? "" : row[i]);
            }
            System.out.println("[PDF-ROW] " + line);
        }
    }
}
