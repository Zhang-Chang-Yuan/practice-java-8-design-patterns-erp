package erp.bridge.p1;

import java.util.ArrayList;
import java.util.List;

/** 销售月报。 */
public class SalesMonthlyReport extends Report {
    public SalesMonthlyReport(ReportRenderer renderer) {
        super(renderer);
    }

    protected String title() {
        return "销售月报";
    }

    protected List<String[]> loadData() {
        List<String[]> rows = new ArrayList<String[]>();
        rows.add(new String[]{"月份", "客户", "金额"});
        rows.add(new String[]{"2026-10", "华东机械", "120000.00"});
        rows.add(new String[]{"2026-11", "华南电子", "135000.00"});
        rows.add(new String[]{"2026-12", "西部重工", "88000.00"});
        return rows;
    }
}
