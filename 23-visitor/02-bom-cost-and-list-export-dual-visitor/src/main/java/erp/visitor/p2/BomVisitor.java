package erp.visitor.p2;

/**
 * BOM 访问者
 */
public interface BomVisitor {
    /** TODO: 访问采购件 */
    void visit(MaterialNode node);

    /** TODO: 访问自制件 */
    void visit(AssemblyNode node);
}
