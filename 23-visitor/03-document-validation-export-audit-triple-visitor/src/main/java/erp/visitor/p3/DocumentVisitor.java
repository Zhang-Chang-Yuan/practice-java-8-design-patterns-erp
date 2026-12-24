package erp.visitor.p3;

/** 单据访问者。 */
public interface DocumentVisitor {
    void visit(HeaderPart p);

    void visit(DetailPart p);

    void visit(TotalPart p);

    void visit(NotePart p);
}
