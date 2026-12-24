package erp.visitor.p1;

/** 文本块。 */
public class TextBlock implements ReportElement {
    private final String name;
    private final String content;

    public TextBlock(String name, String content) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        if (content == null) {
            throw new IllegalArgumentException("content 不能为空");
        }
        this.name = name.trim();
        this.content = content;
    }

    public void accept(ElementVisitor v) {
        v.visit(this);
    }

    public String getName() { return name; }
    public String getContent() { return content; }
}
