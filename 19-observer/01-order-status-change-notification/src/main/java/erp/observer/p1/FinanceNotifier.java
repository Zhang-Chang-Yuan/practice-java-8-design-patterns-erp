package erp.observer.p1;

/** 财务通知（仅在 PAID 时开票）。 */
public class FinanceNotifier implements OrderObserver {
    private int invoiceCount;

    public void onStatusChanged(OrderEvent e) {
        if (!"PAID".equals(e.getToStatus())) {
            return;
        }
        invoiceCount++;
        System.out.println("[FINANCE] 财务：订单 " + e.getOrderNo()
                + " 开票，金额=" + e.getAmount().toPlainString());
    }

    public String name() {
        return "财务开票";
    }

    public int getInvoiceCount() {
        return invoiceCount;
    }
}
