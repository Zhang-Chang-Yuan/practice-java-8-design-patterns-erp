package erp.facade.p3;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 对账报告。 */
public class ReconciliationReport {
    private final String supplier;
    private final YearMonth period;
    private final List<DiffItem> diffs = new ArrayList<DiffItem>();

    public ReconciliationReport(String supplier, YearMonth period) {
        if (supplier == null || supplier.trim().isEmpty()) {
            throw new IllegalArgumentException("supplier 不能为空");
        }
        if (period == null) {
            throw new IllegalArgumentException("period 不能为空");
        }
        this.supplier = supplier.trim();
        this.period = period;
    }

    public void addDiff(DiffItem item) {
        if (item == null) {
            throw new IllegalArgumentException("DiffItem 不能为空");
        }
        diffs.add(item);
    }

    public List<DiffItem> getDiffs() {
        return Collections.unmodifiableList(diffs);
    }

    public int countOf(String type) {
        int count = 0;
        for (DiffItem diff : diffs) {
            if (diff.getType().equals(type)) {
                count++;
            }
        }
        return count;
    }

    public String summary() {
        return "供应商=" + supplier + ", 账期=" + period
                + ", 合计=" + diffs.size()
                + " [AMOUNT_DIFF=" + countOf("AMOUNT_DIFF")
                + ", MISSING_INVOICE=" + countOf("MISSING_INVOICE")
                + ", MISSING_GRN=" + countOf("MISSING_GRN") + "]";
    }

    public String getSupplier() { return supplier; }
    public YearMonth getPeriod() { return period; }
}
