package erp.visitor.p2;

/** BOM 访问者。 */
public interface BomVisitor {
    void visit(MaterialNode node);

    void visit(AssemblyNode node);
}
