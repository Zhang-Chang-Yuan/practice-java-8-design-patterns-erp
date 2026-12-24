package erp.visitor.p1;

/** 表格元素。 */
public class TableElement implements ReportElement {
    private final String name;
    private final int rows;
    private final int cols;

    public TableElement(String name, int rows, int cols) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        if (rows < 0 || cols < 0) {
            throw new IllegalArgumentException("rows/cols 不能为负");
        }
        this.name = name.trim();
        this.rows = rows;
        this.cols = cols;
    }

    public void accept(ElementVisitor v) {
        v.visit(this);
    }

    public String getName() { return name; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
}
