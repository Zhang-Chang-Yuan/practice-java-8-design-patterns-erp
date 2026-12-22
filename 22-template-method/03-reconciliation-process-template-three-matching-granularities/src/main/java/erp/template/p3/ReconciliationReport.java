package erp.template.p3;

import java.util.*;
import java.time.*;
import java.io.*;

/**
 * 对账报告
 */
public class ReconciliationReport {
    private final String supplier;
    private final YearMonth period;
    private final List<String> diffs = new ArrayList<String>();
    private boolean fileGenerated;
    private boolean notified;

    public ReconciliationReport(String supplier, YearMonth period) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void addDiff(String diff) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int diffCount() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> getDiffs() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void markFileGenerated() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void markNotified() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
