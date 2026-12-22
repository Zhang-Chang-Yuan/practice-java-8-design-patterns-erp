package erp.visitor.p3;

/**
 * 单据元素
 */
public interface DocumentPart {
    /** TODO: 接受访问者 */
    void accept(DocumentVisitor v);

    /** TODO: 元素标题 */
    String title();
}
