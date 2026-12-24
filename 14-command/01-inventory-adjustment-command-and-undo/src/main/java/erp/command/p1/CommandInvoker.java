package erp.command.p1;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** 命令调用者：执行成功后入历史，undoLast 逆序撤销。 */
public class CommandInvoker {
    private final Deque<Command> history = new ArrayDeque<Command>();

    public void execute(Command cmd) {
        if (cmd == null) {
            throw new IllegalArgumentException("cmd 不能为空");
        }
        // 只有执行成功才入栈，避免撤销一个从未生效的命令
        cmd.execute();
        history.addLast(cmd);
    }

    public boolean undoLast() {
        if (history.isEmpty()) {
            return false;
        }
        Command cmd = history.removeLast();
        cmd.undo();
        return true;
    }

    public List<String> history() {
        List<String> descriptions = new ArrayList<String>(history.size());
        for (Command command : history) {
            descriptions.add(command.description());
        }
        return Collections.unmodifiableList(descriptions);
    }
}
