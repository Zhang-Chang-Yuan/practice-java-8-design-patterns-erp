package erp.command.p3;

import java.util.*;
import java.util.concurrent.*;
import java.nio.file.*;

/**
 * Saga 执行器
 */
public class SagaExecutor {
    private final List<CompensableCommand> steps = new ArrayList<CompensableCommand>();
    private final Path dir = Paths.get("out");

    public SagaExecutor add(CompensableCommand cmd) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean run(String sagaId) {
        // TODO: 顺序执行 + 失败逆序补偿 + 写日志
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean resume(String sagaId) {
        // TODO: 读日志，对 DONE 未补偿的步骤执行 compensate
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private void log(String sagaId, int seq, String cmdId, String status) {
        // TODO: 追加一行并 flush
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> readLog(String sagaId) {
        // TODO: 读日志行
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
