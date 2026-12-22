package erp.decorator.p2;

import java.util.*;

/**
 * 报表数据
 */
public class ReportData {
    private String title;
    private final List<String[]> rows = new ArrayList<String[]>();

    public void addRow(String... cells) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getTitle() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String[]> getRows() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
