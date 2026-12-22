package erp.memento.p2;

/**
 * 月结执行器
 */
public class MonthEndRunner {
    private final Ledger ledger;
    private final SnapshotManager manager;

    public MonthEndRunner(Ledger ledger, SnapshotManager manager) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean run(String period, boolean failAtStep3) {
        // TODO: 先快照再执行三步（计提/结转/凭证），失败则 restore 并返回 false
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
