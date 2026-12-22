package erp.memento.p1;

/**
 * 单据（Originator）
 */
public class Document {
    private StringBuilder content = new StringBuilder();
    private int cursor;
    private String selection = "";

    public void type(String text) {
        // TODO: 追加到光标处并移动光标
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public EditorMemento save() {
        // TODO: 返回当前状态快照
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void restore(EditorMemento m) {
        // TODO: 恢复三个字段
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getContent() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int getCursor() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
