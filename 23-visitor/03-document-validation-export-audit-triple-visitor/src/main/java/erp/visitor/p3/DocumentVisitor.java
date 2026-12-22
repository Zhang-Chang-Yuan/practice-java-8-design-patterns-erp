package erp.visitor.p3;

/**
 * 单据访问者
 */
public interface DocumentVisitor {
    /** TODO: 访问表头 */
    void visit(HeaderPart p);

    /** TODO: 访问明细 */
    void visit(DetailPart p);

    /** TODO: 访问合计 */
    void visit(TotalPart p);

    /** TODO: 访问附注 */
    void visit(NotePart p);
}
