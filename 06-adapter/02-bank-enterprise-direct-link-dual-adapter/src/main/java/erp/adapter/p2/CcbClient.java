package erp.adapter.p2;

/**
 * 建行 SDK（模拟，不能改）
 */
public class CcbClient {
    public String send(String body, String sign) {
        // TODO: 模拟：body 含 amount= 就返回 code=SUCCESS;...
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String rsaSign(String body) {
        // TODO: 返回模拟签名
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
