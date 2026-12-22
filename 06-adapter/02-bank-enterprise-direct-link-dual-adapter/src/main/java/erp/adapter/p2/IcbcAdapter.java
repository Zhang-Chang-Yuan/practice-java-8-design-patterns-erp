package erp.adapter.p2;

/**
 * 工行适配器
 */
public class IcbcAdapter implements PaymentGateway {
    private final IcbcClient client = new IcbcClient();

    public PaymentResult pay(PaymentRequest req) {
        // TODO: 组装 XML（金额换算成分）+ 签名 + 提交 + 解析 retCode
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PaymentResult query(String tradeNo) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String bankCode() {
        // TODO: 返回 ICBC
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
