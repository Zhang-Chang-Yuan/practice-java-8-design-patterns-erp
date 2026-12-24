package erp.memento.p1;

import java.lang.reflect.Method;

/** 单据编辑器撤销/重做验收演示。 */
public class Demo {
    public static void main(String[] args) {
        Document doc = new Document();
        History history = new History();
        history.save(doc.save()); // 初始状态

        String[] edits = {"A", "B", "C", "D", "E"};
        for (int i = 0; i < edits.length; i++) {
            doc.type(edits[i]);
            history.save(doc.save());
            System.out.println("编辑 " + (i + 1) + ": content=" + doc.getContent()
                    + ", cursor=" + doc.getCursor() + ", undoSize=" + history.undoSize());
        }
        check("ABCDE".equals(doc.getContent()), "5 次编辑后内容应为 ABCDE");

        // 撤销 3 次：回到第 2 次编辑后的状态 AB
        EditorMemento m = history.undo();
        check(m != null, "第一次撤销不应返回 null");
        doc.restore(m);
        System.out.println("撤销 1: content=" + doc.getContent() + ", cursor=" + doc.getCursor()
                + ", redoSize=" + history.redoSize());
        m = history.undo();
        doc.restore(m);
        System.out.println("撤销 2: content=" + doc.getContent() + ", cursor=" + doc.getCursor()
                + ", redoSize=" + history.redoSize());
        m = history.undo();
        doc.restore(m);
        System.out.println("撤销 3: content=" + doc.getContent() + ", cursor=" + doc.getCursor()
                + ", redoSize=" + history.redoSize());
        check("AB".equals(doc.getContent()) && doc.getCursor() == 2,
                "撤销 3 次后应回到第 2 次编辑后的 AB，实际=" + doc.getContent());
        check(history.redoSize() == 3, "撤销 3 次后 redo 栈应有 3 个状态");

        // 重做 1 次：回到第 3 次编辑后的 ABC
        m = history.redo();
        check(m != null, "第一次重做不应返回 null");
        doc.restore(m);
        System.out.println("重做 1: content=" + doc.getContent() + ", cursor=" + doc.getCursor()
                + ", redoSize=" + history.redoSize());
        check("ABC".equals(doc.getContent()) && doc.getCursor() == 3,
                "重做 1 次后应回到第 3 次编辑后的 ABC，实际=" + doc.getContent());

        // 撤销后再编辑：redo 栈必须清空
        doc.type("X");
        history.save(doc.save());
        check("ABCX".equals(doc.getContent()), "新编辑后内容应为 ABCX");
        check(history.redoSize() == 0, "撤销后再编辑必须清空 redo 栈");
        check(history.redo() == null, "清空后 redo 应返回 null");
        System.out.println("撤销后新编辑: content=" + doc.getContent()
                + ", redoSize=" + history.redoSize());

        // 容量上限 20：连续 25 次编辑后 undoSize 不超过 20
        Document capDoc = new Document();
        History capHistory = new History();
        capHistory.save(capDoc.save());
        for (int i = 0; i < 25; i++) {
            capDoc.type("x");
            capHistory.save(capDoc.save());
        }
        check(capHistory.undoSize() <= 20,
                "连续编辑 25 次后 undoSize 不得超过 20，实际=" + capHistory.undoSize());
        check(capHistory.undoSize() == 20, "容量应保留最近 20 步，实际=" + capHistory.undoSize());
        System.out.println("容量测试: 25 次编辑后 undoSize=" + capHistory.undoSize()
                + ", redoSize=" + capHistory.redoSize());

        // 空栈 undo/redo 返回 null 而非异常
        History emptyHistory = new History();
        check(emptyHistory.undo() == null && emptyHistory.redo() == null,
                "空栈 undo/redo 应返回 null");

        // EditorMemento 不应有任何 setter
        for (Method method : EditorMemento.class.getMethods()) {
            check(!method.getName().startsWith("set"),
                    "EditorMemento 不应有 setter: " + method.getName());
        }
        System.out.println("[PASS] EditorMemento 无 setter，快照只读");

        try {
            doc.restore(null);
            throw new AssertionError("restore(null) 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            history.save(null);
            throw new AssertionError("save(null) 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 18-1 单据编辑器撤销/重做全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
