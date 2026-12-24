package erp.facade.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 月结门面：按顺序执行步骤；失败时倒序补偿已成功步骤，补偿失败只记录不中断。
 */
public class MonthEndFacade {
    private final List<CloseStep> steps = new ArrayList<CloseStep>();
    private boolean dryRun;

    public void addStep(CloseStep step) {
        if (step == null) {
            throw new IllegalArgumentException("CloseStep 不能为空");
        }
        steps.add(step);
    }

    public void setDryRun(boolean dryRun) {
        this.dryRun = dryRun;
    }

    public CloseResult run(String period) {
        long start = System.nanoTime();
        CloseResult result = new CloseResult();

        if (period == null || period.trim().isEmpty()) {
            result.fail("参数校验", "period 不能为空");
            result.setCostMs(TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start));
            return result;
        }
        if (steps.isEmpty()) {
            result.fail("前置校验", "没有注册任何月结步骤");
            result.setCostMs(TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start));
            return result;
        }

        if (dryRun) {
            for (CloseStep step : steps) {
                System.out.println("[DRY-RUN] 校验步骤: " + step.name() + " period=" + period);
            }
            result.setMessage("dryRun 模式：参数与 " + steps.size() + " 个步骤校验通过，未执行");
            result.setCostMs(TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start));
            return result;
        }

        for (int i = 0; i < steps.size(); i++) {
            CloseStep step = steps.get(i);
            try {
                step.execute(period);
                result.addSucceeded(step.name());
            } catch (RuntimeException e) {
                result.fail(step.name(), e.getMessage());
                // 只补偿已经成功的步骤，且严格倒序
                for (int j = i - 1; j >= 0; j--) {
                    CloseStep completed = steps.get(j);
                    try {
                        completed.compensate(period);
                        result.addCompensated(completed.name());
                    } catch (RuntimeException compensationError) {
                        // best effort：补偿失败只记录，继续补偿更早的步骤
                        result.addCompensationFailure(completed.name(), compensationError.getMessage());
                    }
                }
                result.setCostMs(TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start));
                return result;
            }
        }

        result.setMessage("全部步骤执行成功");
        result.setCostMs(TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start));
        return result;
    }

    public List<CloseStep> getSteps() {
        return Collections.unmodifiableList(steps);
    }
}
