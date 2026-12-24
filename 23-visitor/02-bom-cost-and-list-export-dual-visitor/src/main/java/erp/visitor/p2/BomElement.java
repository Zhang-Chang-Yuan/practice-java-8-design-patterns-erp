package erp.visitor.p2;

/** BOM 元素：稳定结构，只暴露数据与双分派入口。 */
public interface BomElement {
    void accept(BomVisitor v);

    String code();
}
