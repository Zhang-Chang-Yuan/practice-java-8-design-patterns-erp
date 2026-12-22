package erp.facade.p2;

/**
 * 银行对账（子系统，可配置为失败）
 */
public class BankReconcileStep implements CloseStep {
    private boolean fail = true;

    public BankReconcileStep(boolean fail) {
        // TODO: 控制是否失败，便于 Demo
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void execute(String period) {
        // TODO: fail 为 true 抛 IllegalStateException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void compensate(String period) {
        // TODO: 对账通常不可补偿，打印说明并正常返回
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
