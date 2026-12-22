package erp.visitor.p1;

/**
 * 元素访问者
 */
public interface ElementVisitor {
    /** TODO: 访问文本块 */
    void visit(TextBlock e);

    /** TODO: 访问表格 */
    void visit(TableElement e);

    /** TODO: 访问图表 */
    void visit(ChartElement e);
}
