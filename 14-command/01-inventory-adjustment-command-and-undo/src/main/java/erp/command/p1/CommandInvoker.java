package erp.command.p1;

import java.util.*;

/**
 * 调用者（历史栈）
 */
public class CommandInvoker {
    private final Deque<Command> history = new ArrayDeque<Command>();

    public void execute(Command cmd) {
        // TODO: 执行并压栈
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean undoLast() {
        // TODO: 栈空返回 false
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> history() {
        // TODO: 返回描述列表
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
