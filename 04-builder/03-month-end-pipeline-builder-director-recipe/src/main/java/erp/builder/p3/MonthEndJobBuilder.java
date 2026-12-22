package erp.builder.p3;

import java.util.*;

/**
 * 月结作业构建器
 */
public class MonthEndJobBuilder {
    private final List<MonthEndStep> steps = new ArrayList<MonthEndStep>();

    public MonthEndJobBuilder step(MonthEndStep step) {
        // TODO: 追加（null 要拒绝）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public MonthEndJobBuilder stepsIf(boolean condition, MonthEndStep... candidates) {
        // TODO: 条件成立才追加
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public MonthEndJobBuilder skip(String stepName) {
        // TODO: 按名字移除已加的步骤
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public MonthEndJob build(String name) {
        // TODO: 校验非空 + 锁账必须在最后，然后返回不可变作业
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
