package erp.visitor.p1;

/** 报表元素：只提供数据与双分派入口。 */
public interface ReportElement {
    void accept(ElementVisitor v);

    String getName();
}
