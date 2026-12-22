package erp.adapter.p3;

/**
 * 税控盘厂商 SDK（不能改）
 */
public class TaxSdk {
    public boolean doPrint(String json) {
        // TODO: 模拟：json 含 invoiceNo 返回 true
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean doVoid(String no, String reason) {
        // TODO: 模拟：reason 为空返回 false
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int stock() {
        // TODO: 返回固定 100
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
