package erp.flyweight.p2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** 工作表：批量生成单元格并统计样式复用。 */
public class Sheet {
    private static final String[] FONTS = {"Arial", "Arial", "Arial"};
    private static final String[] BORDERS = {"thin", "thin", "bold"};
    private static final String[] BGS = {"#FFFFFF", "#F5F5F5", "#FFF2CC"};
    private static final String[] ALIGNS = {"left", "center", "right"};

    private final List<Cell> cells = new ArrayList<Cell>();

    public void fill(int rows, int cols, StyleFactory factory) {
        if (rows < 0 || cols < 0) {
            throw new IllegalArgumentException("rows/cols 不能为负数");
        }
        if (factory == null) {
            throw new IllegalArgumentException("factory 不能为空");
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int kind = (r + c) % 3;
                CellStyle style = factory.get(FONTS[kind], BORDERS[kind], BGS[kind], ALIGNS[kind]);
                cells.add(new Cell(r, c, String.valueOf(r * c), style));
            }
        }
    }

    public int cellCount() {
        return cells.size();
    }

    public long distinctStyles() {
        Set<CellStyle> styles = new HashSet<CellStyle>();
        for (Cell cell : cells) {
            styles.add(cell.getStyle());
        }
        return styles.size();
    }

    public Cell firstCell() {
        return cells.isEmpty() ? null : cells.get(0);
    }
}
