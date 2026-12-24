package erp.command.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 批量执行器：失败时逆序回滚已成功命令，并支持按已执行顺序重放。 */
public class BatchInvoker {
    private final List<Command> executed = new ArrayList<Command>();
    private final List<String> logs = new ArrayList<String>();

    public boolean runAll(List<Command> commands) {
        if (commands == null) {
            throw new IllegalArgumentException("commands 不能为空");
        }
        executed.clear();
        logs.clear();
        int success = 0;
        for (Command cmd : commands) {
            if (cmd == null) {
                logs.add("FAILED <null> reason=命令为 null");
                rollbackExecuted();
                return false;
            }
            try {
                cmd.execute();
                executed.add(cmd);
                success++;
                logs.add("EXECUTE " + cmd.description());
            } catch (RuntimeException e) {
                logs.add("FAILED " + cmd.description() + " reason=" + e.getMessage());
                rollbackExecuted();
                logs.add("BATCH RESULT: FAILED, 成功数=" + success
                        + ", 回滚数=" + success + ", 原因=" + e.getMessage());
                return false;
            }
        }
        logs.add("BATCH RESULT: SUCCESS, 成功数=" + success);
        return true;
    }

    /** 依赖 Ledger.post 的幂等拒绝：重放已过账命令会失败并被记录为跳过，不会重复记账。 */
    public void replay() {
        if (executed.isEmpty()) {
            logs.add("REPLAY 无可重放命令");
            return;
        }
        List<Command> snapshot = new ArrayList<Command>(executed);
        for (Command cmd : snapshot) {
            try {
                cmd.execute();
                logs.add("REPLAY-OK " + cmd.description());
            } catch (RuntimeException e) {
                // 幂等重放：已经执行过的副作用被拒绝，不改变账套
                logs.add("REPLAY-SKIPPED " + cmd.description() + " reason=" + e.getMessage());
            }
        }
    }

    public List<String> logs() {
        return Collections.unmodifiableList(new ArrayList<String>(logs));
    }

    private void rollbackExecuted() {
        for (int i = executed.size() - 1; i >= 0; i--) {
            Command done = executed.get(i);
            try {
                done.undo();
                logs.add("ROLLBACK " + done.description());
            } catch (RuntimeException rollbackError) {
                logs.add("ROLLBACK-FAIL " + done.description()
                        + " reason=" + rollbackError.getMessage());
            }
        }
        executed.clear();
    }
}
