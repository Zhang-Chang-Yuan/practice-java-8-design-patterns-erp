package erp.adapter.p3;

/** 老系统只认的打印机接口/类。 */
public class LegacyPrinter {
    private String lastCode;
    private double lastAmount;

    /** 老接口签名：金额为 double，保留它是为了模拟旧系统边界。 */
    public void printInvoice(String code, double amount) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        this.lastCode = code;
        this.lastAmount = amount;
        System.out.println("[LEGACY-PRINTER] code=" + code + ", amount=" + amount);
    }

    public String getLastCode() {
        return lastCode;
    }

    public double getLastAmount() {
        return lastAmount;
    }
}
