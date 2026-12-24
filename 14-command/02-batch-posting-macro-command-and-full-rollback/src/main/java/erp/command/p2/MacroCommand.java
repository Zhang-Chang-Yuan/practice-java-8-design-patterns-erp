package erp.command.p2;

import java.util.ArrayList;
import java.util.List;

/** 宏命令：顺序执行，逆序撤销。 */
public class MacroCommand implements Command {
    private final List<Command> commands = new ArrayList<Command>();

    public MacroCommand add(Command cmd) {
        if (cmd == null) {
            throw new IllegalArgumentException("cmd 不能为空");
        }
        commands.add(cmd);
        return this;
    }

    public void execute() {
        for (Command command : commands) {
            command.execute();
        }
    }

    public void undo() {
        for (int i = commands.size() - 1; i >= 0; i--) {
            commands.get(i).undo();
        }
    }

    public String description() {
        return "宏命令(" + commands.size() + " 条命令)";
    }
}
