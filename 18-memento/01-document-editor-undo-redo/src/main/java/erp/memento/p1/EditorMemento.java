package erp.memento.p1;

/** 编辑器快照（不可变，仅 getter）。 */
public final class EditorMemento {
    private final String content;
    private final int cursor;
    private final String selection;
    private final long timestamp;

    public EditorMemento(String content, int cursor, String selection, long timestamp) {
        if (content == null) {
            throw new IllegalArgumentException("content 不能为空");
        }
        if (cursor < 0 || cursor > content.length()) {
            throw new IllegalArgumentException("cursor 越界: " + cursor + ", 内容长度=" + content.length());
        }
        this.content = content;
        this.cursor = cursor;
        this.selection = selection == null ? "" : selection;
        this.timestamp = timestamp;
    }

    public String getContent() { return content; }
    public int getCursor() { return cursor; }
    public String getSelection() { return selection; }
    public long getTimestamp() { return timestamp; }
}
