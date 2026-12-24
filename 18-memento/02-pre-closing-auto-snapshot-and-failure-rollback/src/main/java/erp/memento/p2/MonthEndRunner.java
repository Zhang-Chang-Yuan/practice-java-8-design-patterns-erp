package erp.memento.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 月结执行器：执行前自动快照，失败自动回滚到快照并记录。 */
public class MonthEndRunner {
    private final Ledger ledger;
    private final SnapshotManager manager;
    private final List<String> logs = new ArrayList<String>();
    private int lastVersionBeforeRollback = -1;

    public MonthEndRunner(Ledger ledger, SnapshotManager manager) {
        if (ledger == null || manager == null) {
            throw new IllegalArgumentException("ledger/manager 不能为空");
        }
        this.ledger = ledger;
        this.manager = manager;
    }

    public boolean run(String period, boolean failAtStep3) {
        if (period == null || period.trim().isEmpty()) {
            throw new IllegalArgumentException("period 不能为空");
        }
        String normalizedPeriod = period.trim();
        ledger.beginPeriod(normalizedPeriod);
        String tag = "PRE-" + normalizedPeriod;
        LedgerMemento before = ledger.snapshot(tag);
        manager.save(tag, before);

        try {
            ledger.post("计提费用", new BigDecimal("-100.00"));
            ledger.post("结转成本", new BigDecimal("-200.00"));
            if (failAtStep3) {
                throw new IllegalStateException("第3步生成月结凭证失败");
            }
            ledger.post("月结凭证", new BigDecimal("-50.00"));
            logs.add("SUCCESS period=" + normalizedPeriod + ", tag=" + tag
                    + ", snapshotVersion=" + before.getVersion()
                    + ", finalVersion=" + ledger.getVersion());
            return true;
        } catch (RuntimeException e) {
            lastVersionBeforeRollback = ledger.getVersion();
            ledger.restore(before);
            logs.add("FAILED period=" + normalizedPeriod + ", step=3, reason=" + e.getMessage()
                    + ", restoreTag=" + tag + ", version "
                    + lastVersionBeforeRollback + " -> " + ledger.getVersion());
            return false;
        }
    }

    public List<String> getLogs() {
        return Collections.unmodifiableList(new ArrayList<String>(logs));
    }

    public int getLastVersionBeforeRollback() {
        return lastVersionBeforeRollback;
    }
}
