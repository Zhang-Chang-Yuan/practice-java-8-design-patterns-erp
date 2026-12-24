package erp.template.p3;

import java.time.YearMonth;

/** 按日期汇总比对金额。 */
public class ByDateReconciler extends AbstractReconciler {
    protected void match(ReconciliationReport report) {
        compareGrouped(report,
                sumBy(purchaseRows(), "date"),
                sumBy(invoiceRows(), "date"),
                "DATE");
    }

    protected void load(String supplier, YearMonth period) {
        System.out.println("[按日期加载] supplier=" + supplier + ", period=" + period);
    }
}
