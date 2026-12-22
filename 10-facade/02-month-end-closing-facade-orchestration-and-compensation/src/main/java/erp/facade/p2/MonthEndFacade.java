package erp.facade.p2;

import java.util.*;

/**
 * 月结门面
 */
public class MonthEndFacade {
    private final List<CloseStep> steps = new ArrayList<CloseStep>();
    private boolean dryRun;

    public void addStep(CloseStep step) {
        // TODO: 按执行顺序注册
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setDryRun(boolean dryRun) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public CloseResult run(String period) {
        // TODO: 顺序执行 + 失败倒序补偿 + 计时；dryRun 只打印不执行
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
