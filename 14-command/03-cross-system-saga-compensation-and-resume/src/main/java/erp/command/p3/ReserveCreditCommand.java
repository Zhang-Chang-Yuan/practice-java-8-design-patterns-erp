package erp.command.p3;

import java.math.BigDecimal;

/**
 * 占信用额度（子系统 B）
 */
public class ReserveCreditCommand implements CompensableCommand {
    private BigDecimal credit = new BigDecimal("10000");
    private boolean shouldFail;

    public ReserveCreditCommand(boolean shouldFail) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String id() {
        // TODO: 返回 STEP_RESERVE_CREDIT
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void execute() {
        // TODO: shouldFail 时抛 IllegalStateException，否则扣减额度
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void compensate() {
        // TODO: 释放额度
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
