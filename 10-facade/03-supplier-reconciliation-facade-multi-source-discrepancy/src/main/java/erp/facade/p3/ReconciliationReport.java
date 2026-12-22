package erp.facade.p3;

import java.util.*;
import java.time.*;

/**
 * 对账报告
 */
public class ReconciliationReport {
    private String supplier;
    private YearMonth period;
    private final List<DiffItem> diffs = new ArrayList<DiffItem>();

    public void addDiff(DiffItem item) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<DiffItem> getDiffs() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int countOf(String type) {
        // TODO: 按类型统计
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String summary() {
        // TODO: 三类差异各几条 + 合计
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
