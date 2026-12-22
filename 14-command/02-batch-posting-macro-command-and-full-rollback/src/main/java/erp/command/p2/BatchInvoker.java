package erp.command.p2;

import java.util.*;

/**
 * 批量执行器
 */
public class BatchInvoker {
    private final List<Command> executed = new ArrayList<Command>();
    private final List<String> logs = new ArrayList<String>();

    public boolean runAll(List<Command> commands) {
        // TODO: 顺序执行，失败则逆序 undo 已成功的，返回是否全部成功
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void replay() {
        // TODO: 按执行顺序重放（依赖幂等）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> logs() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
