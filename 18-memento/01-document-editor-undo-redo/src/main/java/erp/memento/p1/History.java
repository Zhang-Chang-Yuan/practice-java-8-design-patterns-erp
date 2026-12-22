package erp.memento.p1;

import java.util.*;

/**
 * 历史（Caretaker）
 */
public class History {
    private final Deque<EditorMemento> undo = new ArrayDeque<EditorMemento>();
    private final Deque<EditorMemento> redo = new ArrayDeque<EditorMemento>();
    private static final int MAX = 20;

    public void save(EditorMemento m) {
        // TODO: 压栈并清空 redo；超过 MAX 丢弃最旧
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public EditorMemento undo() {
        // TODO: 栈空返回 null，否则弹出并把当前状态压入 redo
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public EditorMemento redo() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int undoSize() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int redoSize() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
