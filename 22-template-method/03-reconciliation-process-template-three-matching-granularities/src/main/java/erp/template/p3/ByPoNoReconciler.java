package erp.template.p3;

/** 按采购单号分组比对金额。 */
public class ByPoNoReconciler extends AbstractReconciler {
    protected void match(ReconciliationReport report) {
        compareGrouped(report,
                sumBy(purchaseRows(), "po"),
                sumBy(invoiceRows(), "po"),
                "PO");
    }
}
