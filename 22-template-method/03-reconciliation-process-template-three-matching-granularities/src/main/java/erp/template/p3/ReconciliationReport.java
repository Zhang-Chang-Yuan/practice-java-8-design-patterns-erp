package erp.template.p3;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 对账报告。 */
public class ReconciliationReport {
    private final String supplier;
    private final YearMonth period;
    private final List<String> diffs = new ArrayList<String>();
    private boolean fileGenerated;
    private boolean notified;
    private String error;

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

    public void addDiff(String diff) {
        if (diff == null || diff.trim().isEmpty()) {
            throw new IllegalArgumentException("diff 不能为空");
        }
        diffs.add(diff);
    }

    public int diffCount() {
        return diffs.size();
    }

    public List<String> getDiffs() {
        return Collections.unmodifiableList(new ArrayList<String>(diffs));
    }

    public void sortDiffs() {
        Collections.sort(diffs);
    }

    public void markFileGenerated() {
        fileGenerated = true;
    }

    public void markNotified() {
        notified = true;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public boolean isFileGenerated() { return fileGenerated; }
    public boolean isNotified() { return notified; }
    public String getSupplier() { return supplier; }
    public YearMonth getPeriod() { return period; }

    @Override
    public String toString() {
        return "ReconciliationReport{supplier='" + supplier + "', period=" + period
                + ", diffCount=" + diffs.size() + ", fileGenerated=" + fileGenerated
                + ", notified=" + notified + ", error='" + error + "', diffs=" + diffs + "}";
    }
}
