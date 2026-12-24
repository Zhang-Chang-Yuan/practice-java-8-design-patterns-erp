package erp.bridge.p1;

import java.util.ArrayList;
import java.util.List;

/** 库存周转报。 */
public class InventoryTurnoverReport extends Report {
    public InventoryTurnoverReport(ReportRenderer renderer) {
        super(renderer);
    }

    protected String title() {
        return "库存周转报";
    }

    protected List<String[]> loadData() {
        List<String[]> rows = new ArrayList<String[]>();
        rows.add(new String[]{"物料", "期初", "入库", "出库", "结存"});
        rows.add(new String[]{"M001", "100", "50", "80", "70"});
        rows.add(new String[]{"M002", "60", "20", "35", "45"});
        rows.add(new String[]{"M003", "30", "10", "25", "15"});
        return rows;
    }
}
