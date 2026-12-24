package erp.command.p3;

import java.math.BigDecimal;

/** 占信用额度（子系统 B）。 */
public class ReserveCreditCommand implements CompensableCommand {
    private static final BigDecimal RESERVE_AMOUNT = new BigDecimal("1000.00");

    private BigDecimal credit = new BigDecimal("10000.00");
    private final boolean shouldFail;
    private boolean executed;
    private boolean compensated;
    private int compensateCount;

    public ReserveCreditCommand(boolean shouldFail) {
        this.shouldFail = shouldFail;
    }

    public String id() {
        return "STEP_RESERVE_CREDIT";
    }

    public void execute() {
        if (shouldFail) {
            throw new IllegalStateException("信用额度系统故障，占用额度失败");
        }
        if (credit.compareTo(RESERVE_AMOUNT) < 0) {
            throw new IllegalStateException("信用额度不足，当前=" + credit.toPlainString());
        }
        credit = credit.subtract(RESERVE_AMOUNT);
        executed = true;
        compensated = false;
        System.out.println("[B-信用] 占用额度 " + RESERVE_AMOUNT.toPlainString()
                + "，剩余=" + credit.toPlainString());
    }

    public void compensate() {
        if (compensated) {
            System.out.println("[B-信用] 补偿幂等跳过，剩余=" + credit.toPlainString());
            return;
        }
        if (executed) {
            credit = credit.add(RESERVE_AMOUNT);
            compensateCount++;
        }
        executed = false;
        compensated = true;
        System.out.println("[B-信用] 释放额度 " + RESERVE_AMOUNT.toPlainString()
                + "，剩余=" + credit.toPlainString());
    }

    public BigDecimal getCredit() {
        return credit;
    }

    public int getCompensateCount() {
        return compensateCount;
    }
}
