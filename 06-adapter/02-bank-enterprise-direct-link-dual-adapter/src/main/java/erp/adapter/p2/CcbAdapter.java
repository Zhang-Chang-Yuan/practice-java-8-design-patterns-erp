package erp.adapter.p2;

/**
 * 建行适配器
 */
public class CcbAdapter implements PaymentGateway {
    private final CcbClient client = new CcbClient();

    public PaymentResult pay(PaymentRequest req) {
        // TODO: 组装 key=value 串 + RSA 签名 + 解析 code
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PaymentResult query(String tradeNo) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String bankCode() {
        // TODO: 返回 CCB
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
