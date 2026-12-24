package erp.memento.p1;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 历史（Caretaker）。save 保存“编辑后的当前状态”：先把前一个 current 推入 undo，
 * 再清空 redo。undo/redo 返回应恢复到 Document 的快照（栈空返回 null）。
 */
public class History {
    private final Deque<EditorMemento> undo = new ArrayDeque<EditorMemento>();
    private final Deque<EditorMemento> redo = new ArrayDeque<EditorMemento>();
    private EditorMemento current;
    private static final int MAX = 20;

    public void save(EditorMemento m) {
        if (m == null) {
            throw new IllegalArgumentException("memento 不能为空");
        }
        if (current != null) {
            undo.push(current);
            while (undo.size() > MAX) {
                undo.removeLast(); // 超出容量丢弃最旧状态
            }
        }
        redo.clear();
        current = m;
    }

    public EditorMemento undo() {
        if (undo.isEmpty()) {
            return null;
        }
        if (current != null) {
            redo.push(current);
            while (redo.size() > MAX) {
                redo.removeLast();
            }
        }
        current = undo.pop();
        return current;
    }

    public EditorMemento redo() {
        if (redo.isEmpty()) {
            return null;
        }
        if (current != null) {
            undo.push(current);
            while (undo.size() > MAX) {
                undo.removeLast();
            }
        }
        current = redo.pop();
        return current;
    }

    public int undoSize() {
        return undo.size();
    }

    public int redoSize() {
        return redo.size();
    }
}
