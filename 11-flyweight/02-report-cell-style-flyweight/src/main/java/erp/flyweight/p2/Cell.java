package erp.flyweight.p2;

/** 单元格：外在状态（行列、值）+ 样式享元引用。 */
public class Cell {
    private final int row;
    private final int col;
    private final String value;
    private final CellStyle style;

    public Cell(int row, int col, String value, CellStyle style) {
        if (style == null) {
            throw new IllegalArgumentException("style 不能为空");
        }
        this.row = row;
        this.col = col;
        this.value = value == null ? "" : value;
        this.style = style;
    }

    public CellStyle getStyle() {
        return style;
    }

    @Override
    public String toString() {
        return "Cell{" + row + "," + col + ", value='" + value + "', style=" + style + "}";
    }
}
