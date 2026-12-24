package erp.adapter.p3;

/** 税控盘厂商 SDK（模拟，不修改）。 */
public class TaxSdk {
    public boolean doPrint(String json) {
        return json != null && !json.trim().isEmpty() && json.contains("\"invoiceNo\"");
    }

    public boolean doVoid(String no, String reason) {
        return no != null && !no.trim().isEmpty()
                && reason != null && !reason.trim().isEmpty();
    }

    public int stock() {
        return 100;
    }
}
