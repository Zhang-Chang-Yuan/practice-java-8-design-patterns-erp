package erp.template.p3;

import java.time.*;

/**
 * 按日期对账
 */
public class ByDateReconciler extends AbstractReconciler {
    protected void match(ReconciliationReport report) {
        // TODO: 按日期汇总金额比对
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void load(String supplier, YearMonth period) {
        // TODO: 覆盖默认实现，打印'按日期加载'
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
