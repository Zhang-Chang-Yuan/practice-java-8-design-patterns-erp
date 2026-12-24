package erp.template.p3;

/** 按物料分组比对金额；该供应商不生成差异单文件（只发邮件）。 */
public class ByItemReconciler extends AbstractReconciler {
    protected void match(ReconciliationReport report) {
        compareGrouped(report,
                sumBy(purchaseRows(), "item"),
                sumBy(invoiceRows(), "item"),
                "ITEM");
    }

    protected boolean generateDiffFile() {
        return false;
    }
}
