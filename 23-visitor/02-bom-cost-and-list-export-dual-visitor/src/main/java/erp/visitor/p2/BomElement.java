package erp.visitor.p2;

/**
 * BOM 元素
 */
public interface BomElement {
    /** TODO: 接受访问者 */
    void accept(BomVisitor v);

    /** TODO: 物料编码 */
    String code();
}
