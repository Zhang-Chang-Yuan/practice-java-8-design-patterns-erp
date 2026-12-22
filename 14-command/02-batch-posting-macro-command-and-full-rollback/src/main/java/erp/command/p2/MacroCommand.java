package erp.command.p2;

import java.util.*;

/**
 * 宏命令（组合）
 */
public class MacroCommand implements Command {
    private final List<Command> commands = new ArrayList<Command>();

    public MacroCommand add(Command cmd) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void execute() {
        // TODO: 顺序执行
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void undo() {
        // TODO: 逆序撤销
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String description() {
        // TODO: 返回 N 条命令
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
