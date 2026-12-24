package erp.adapter.p2;

/** 建行 SDK（模拟，不能修改）。报文为 key=value&...，金额单位为元。 */
public class CcbClient {
    public String send(String body, String sign) {
        if (body == null || body.trim().isEmpty()) {
            return "code=FAIL;msg=请求报文为空;tradeNo=";
        }
        if (body.contains("queryTradeNo=")) {
            return "code=SUCCESS;msg=查询成功;tradeNo=" + param(body, "queryTradeNo");
        }
        if (!body.contains("amount=")) {
            return "code=FAIL;msg=缺少 amount;tradeNo=";
        }
        return "code=SUCCESS;msg=支付成功;tradeNo=CCB-" + param(body, "orderNo");
    }

    public String rsaSign(String body) {
        return "RSA-" + Integer.toHexString(body == null ? 0 : body.hashCode());
    }

    private static String param(String body, String name) {
        String prefix = name + "=";
        int start = body.indexOf(prefix);
        if (start < 0) {
            return "";
        }
        start += prefix.length();
        int end = body.indexOf('&', start);
        return end < 0 ? body.substring(start) : body.substring(start, end);
    }
}
