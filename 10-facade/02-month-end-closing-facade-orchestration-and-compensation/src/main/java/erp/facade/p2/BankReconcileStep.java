package erp.facade.p2;

/** 银行对账（可配置失败）。 */
public class BankReconcileStep implements CloseStep {
    private final boolean fail;

    public BankReconcileStep(boolean fail) {
        this.fail = fail;
    }

    public String name() {
        return "银行对账";
    }

    public void execute(String period) {
        if (fail) {
            throw new IllegalStateException("银行对账失败: period=" + period + "，远程系统超时");
        }
        System.out.println("[EXECUTE] 银行对账 period=" + period);
    }

    public void compensate(String period) {
        System.out.println("[COMPENSATE] 银行对账 period=" + period + "（对账通常不可补偿，仅记录）");
    }
}
