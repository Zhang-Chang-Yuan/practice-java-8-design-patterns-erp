package erp.visitor.p1;

/** 元素访问者。 */
public interface ElementVisitor {
    void visit(TextBlock e);

    void visit(TableElement e);

    void visit(ChartElement e);
}
