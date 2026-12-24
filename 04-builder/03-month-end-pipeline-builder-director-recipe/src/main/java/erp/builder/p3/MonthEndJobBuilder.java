package erp.builder.p3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** 月结作业构建器。 */
public class MonthEndJobBuilder {
    private static final String LOCK_STEP_NAME = "锁账";

    private final List<MonthEndStep> steps = new ArrayList<MonthEndStep>();

    public MonthEndJobBuilder step(MonthEndStep step) {
        if (step == null) {
            throw new IllegalArgumentException("step 不能为空");
        }
        steps.add(step);
        return this;
    }

    public MonthEndJobBuilder stepsIf(boolean condition, MonthEndStep... candidates) {
        if (!condition) {
            return this;
        }
        if (candidates == null) {
            throw new IllegalArgumentException("candidates 不能为空");
        }
        for (MonthEndStep candidate : candidates) {
            step(candidate);
        }
        return this;
    }

    public MonthEndJobBuilder skip(String stepName) {
        if (stepName == null || stepName.trim().isEmpty()) {
            throw new IllegalArgumentException("stepName 不能为空");
        }
        String target = stepName.trim();
        Iterator<MonthEndStep> iterator = steps.iterator();
        while (iterator.hasNext()) {
            if (target.equals(iterator.next().name())) {
                iterator.remove();
            }
        }
        return this;
    }

    /**
     * 校验：作业不能为空；若包含“锁账”步骤，必须位于最后一步。
     */
    public MonthEndJob build(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("作业名称不能为空");
        }
        if (steps.isEmpty()) {
            throw new IllegalStateException("月结作业至少需要一个步骤");
        }
        for (int i = 0; i < steps.size(); i++) {
            if (LOCK_STEP_NAME.equals(steps.get(i).name()) && i != steps.size() - 1) {
                throw new IllegalStateException("锁账步骤必须在最后，当前位于第 " + (i + 1) + " 步");
            }
        }
        return new MonthEndJob(name, steps);
    }
}
