package erp.bridge.p1;

import java.util.*;

/**
 * 销售月报
 */
public class SalesMonthlyReport extends Report {
    public SalesMonthlyReport(ReportRenderer renderer) {
        super(renderer);
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected String title() {
        // TODO: 返回 销售月报
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected List<String[]> loadData() {
        // TODO: 写死 3 行数据，列：月份/客户/金额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
