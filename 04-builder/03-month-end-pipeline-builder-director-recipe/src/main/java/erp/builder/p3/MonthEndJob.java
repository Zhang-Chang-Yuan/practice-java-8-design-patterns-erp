package erp.builder.p3;

import java.util.*;

/**
 * 月结作业（不可变的步骤序列）
 */
public final class MonthEndJob {
    private final List<MonthEndStep> steps;
    private final String name;

    public MonthEndJob(String name, List<MonthEndStep> steps) {
        // TODO: 防御性拷贝
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void run(MonthEndContext ctx) {
        // TODO: 按顺序执行，记录耗时与日志；dryRun 时跳过 execute
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> stepNames() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getName() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
