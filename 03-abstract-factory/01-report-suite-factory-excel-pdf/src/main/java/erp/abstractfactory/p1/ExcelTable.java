package erp.abstractfactory.p1;

import java.util.Locale;

/** Excel 表格实现：按列对齐输出。 */
public class ExcelTable implements Table {
    public void render(String[][] data) {
        if (data == null) {
            throw new IllegalArgumentException("data 不能为空");
        }
        System.out.println("[EXCEL-TABLE] 工作表渲染");
        for (String[] row : data) {
            if (row == null) {
                throw new IllegalArgumentException("表格行不能为空");
            }
            StringBuilder line = new StringBuilder();
            for (String cell : row) {
                line.append(String.format(Locale.ROOT, "| %-12s ", cell == null ? "" : cell));
            }
            line.append('|');
            System.out.println(line.toString());
        }
    }
}
