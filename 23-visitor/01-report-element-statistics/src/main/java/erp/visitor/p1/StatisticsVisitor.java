package erp.visitor.p1;

/**
 * 统计访问者
 */
public class StatisticsVisitor implements ElementVisitor {
    private int elements;
    private int chars;
    private int cells;
    private int series;

    public void visit(TextBlock e) {
        // TODO: 累加字符数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(TableElement e) {
        // TODO: 累加 rows*cols
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(ChartElement e) {
        // TODO: 累加 series 数量
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String summary() {
        // TODO: 输出四项统计
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
