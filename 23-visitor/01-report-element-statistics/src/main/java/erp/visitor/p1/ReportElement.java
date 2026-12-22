package erp.visitor.p1;

/**
 * 报表元素
 */
public interface ReportElement {
    /** TODO: 接受访问者（双分派入口） */
    void accept(ElementVisitor v);

    /** TODO: 元素名 */
    String getName();
}
