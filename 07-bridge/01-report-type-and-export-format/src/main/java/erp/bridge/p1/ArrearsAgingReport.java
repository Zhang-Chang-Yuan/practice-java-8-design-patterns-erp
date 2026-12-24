package erp.bridge.p1;

import java.util.ArrayList;
import java.util.List;

/** 应收账龄表。 */
public class ArrearsAgingReport extends Report {
    public ArrearsAgingReport(ReportRenderer renderer) {
        super(renderer);
    }

    protected String title() {
        return "应收账龄表";
    }

    protected List<String[]> loadData() {
        List<String[]> rows = new ArrayList<String[]>();
        rows.add(new String[]{"客户", "1-30天", "31-60天", "60天以上", "合计"});
        rows.add(new String[]{"华东机械", "30000.00", "0.00", "5000.00", "35000.00"});
        rows.add(new String[]{"华南电子", "12000.00", "0.00", "0.00", "12000.00"});
        rows.add(new String[]{"西部重工", "0.00", "45000.00", "0.00", "45000.00"});
        return rows;
    }
}
