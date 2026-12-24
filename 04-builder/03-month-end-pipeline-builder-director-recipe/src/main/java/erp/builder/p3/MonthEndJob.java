package erp.builder.p3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/** 月结作业：不可变的步骤序列。 */
public final class MonthEndJob {
    private final List<MonthEndStep> steps;
    private final String name;

    public MonthEndJob(String name, List<MonthEndStep> steps) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        if (steps == null || steps.isEmpty()) {
            throw new IllegalArgumentException("steps 不能为空");
        }
        List<MonthEndStep> copy = new ArrayList<MonthEndStep>();
        for (MonthEndStep step : steps) {
            if (step == null) {
                throw new IllegalArgumentException("steps 不能包含 null");
            }
            copy.add(step);
        }
        this.name = name.trim();
        this.steps = Collections.unmodifiableList(copy);
    }

    /**
     * 按顺序执行步骤并记录每步耗时；dryRun=true 时只记录跳过日志，不调用 execute。
     */
    public void run(MonthEndContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        long jobStart = System.nanoTime();
        for (int i = 0; i < steps.size(); i++) {
            MonthEndStep step = steps.get(i);
            long stepStart = System.nanoTime();
            if (ctx.isDryRun()) {
                ctx.log("[DRY-RUN] 第 " + (i + 1) + "/" + steps.size()
                        + " 步 " + step.name() + " 跳过执行");
                continue;
            }
            try {
                step.execute(ctx);
            } catch (RuntimeException e) {
                ctx.log("[FAIL] 第 " + (i + 1) + " 步 " + step.name()
                        + " 执行失败: " + e.getMessage());
                throw e;
            }
            long stepMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - stepStart);
            ctx.log("[STEP] 第 " + (i + 1) + " 步 " + step.name()
                    + " 完成，耗时=" + stepMs + " ms");
        }
        long totalMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jobStart);
        ctx.log("[JOB] " + name + " 总耗时=" + totalMs + " ms");
    }

    public List<String> stepNames() {
        List<String> names = new ArrayList<String>(steps.size());
        for (MonthEndStep step : steps) {
            names.add(step.name());
        }
        return Collections.unmodifiableList(names);
    }

    public String getName() {
        return name;
    }
}
