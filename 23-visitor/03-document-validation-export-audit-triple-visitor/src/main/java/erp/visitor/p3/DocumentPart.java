package erp.visitor.p3;

/** 单据元素：只暴露数据和双分派入口，业务逻辑全部在访问者。 */
public interface DocumentPart {
    void accept(DocumentVisitor v);

    String title();
}
