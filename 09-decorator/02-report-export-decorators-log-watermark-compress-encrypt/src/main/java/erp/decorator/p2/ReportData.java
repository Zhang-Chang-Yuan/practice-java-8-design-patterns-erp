package erp.decorator.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 报表数据。 */
public class ReportData {
    private String title = "";
    private final List<String[]> rows = new ArrayList<String[]>();

    public ReportData() {
    }

    public ReportData(String title) {
        this.title = title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public void addRow(String... cells) {
        if (cells == null) {
            throw new IllegalArgumentException("cells 不能为空");
        }
        rows.add(cells.clone());
    }

    public String getTitle() {
        return title;
    }

    public List<String[]> getRows() {
        return Collections.unmodifiableList(rows);
    }
}
