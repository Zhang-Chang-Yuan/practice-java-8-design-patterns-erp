package erp.memento.p1;

/** 单据编辑器（Originator）。 */
public class Document {
    private StringBuilder content = new StringBuilder();
    private int cursor;
    private String selection = "";

    public void type(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text 不能为空");
        }
        int insertAt = Math.max(0, Math.min(cursor, content.length()));
        content.insert(insertAt, text);
        cursor = insertAt + text.length();
        selection = "";
    }

    public EditorMemento save() {
        return new EditorMemento(content.toString(), cursor, selection, System.currentTimeMillis());
    }

    public void restore(EditorMemento m) {
        if (m == null) {
            throw new IllegalArgumentException("memento 不能为空");
        }
        this.content = new StringBuilder(m.getContent());
        this.cursor = m.getCursor();
        this.selection = m.getSelection();
    }

    public String getContent() {
        return content.toString();
    }

    public int getCursor() {
        return cursor;
    }

    public String getSelection() {
        return selection;
    }
}
