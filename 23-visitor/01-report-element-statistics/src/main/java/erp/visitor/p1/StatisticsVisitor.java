package erp.visitor.p1;

/** 统计访问者：统计元素数、字符数、单元格数、图元数。 */
public class StatisticsVisitor implements ElementVisitor {
    private int elements;
    private int chars;
    private int cells;
    private int series;

    public void visit(TextBlock e) {
        elements++;
        chars += e.getContent().length();
        System.out.println("[统计] 文本块 " + e.getName() + " 字符数="
                + e.getContent().length());
    }

    public void visit(TableElement e) {
        elements++;
        int add = e.getRows() * e.getCols();
        cells += add;
        System.out.println("[统计] 表格 " + e.getName() + " " + e.getRows()
                + "x" + e.getCols() + "，单元格=" + add);
    }

    public void visit(ChartElement e) {
        elements++;
        int add = e.getSeries().size();
        series += add;
        System.out.println("[统计] 图表 " + e.getName() + " 图元数=" + add);
    }

    public String summary() {
        return "Statistics{elements=" + elements + ", chars=" + chars
                + ", cells=" + cells + ", series=" + series + "}";
    }

    public int getElements() { return elements; }
    public int getChars() { return chars; }
    public int getCells() { return cells; }
    public int getSeriesCount() { return series; }
}
