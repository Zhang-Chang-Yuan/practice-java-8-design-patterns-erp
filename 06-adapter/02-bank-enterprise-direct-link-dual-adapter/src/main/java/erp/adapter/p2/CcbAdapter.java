package erp.adapter.p2;

import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** 建行适配器：key=value 报文、金额按元、结果码翻译。 */
public class CcbAdapter implements PaymentGateway {
    private final CcbClient client;

    public CcbAdapter() {
        this(new CcbClient());
    }

    public CcbAdapter(CcbClient client) {
        this.client = Objects.requireNonNull(client, "client 不能为空");
    }

    public PaymentResult pay(PaymentRequest req) {
        requireRequest(req);
        // 建行按“元”传输，不换算成分
        String amountYuan = req.getAmount().setScale(2, RoundingMode.HALF_UP).toPlainString();
        String body = "orderNo=" + encode(req.getOrderNo())
                + "&amount=" + amountYuan
                + "&payeeAccount=" + encode(req.getPayeeAccount())
                + "&memo=" + encode(req.getMemo());
        String response;
        try {
            String sign = client.rsaSign(body);
            response = client.send(body, sign);
        } catch (RuntimeException e) {
            throw new PaymentException("建行提交失败: " + e.getMessage(), e);
        }
        return parseResponse(response);
    }

    public PaymentResult query(String tradeNo) {
        if (tradeNo == null || tradeNo.trim().isEmpty()) {
            throw new IllegalArgumentException("tradeNo 不能为空");
        }
        String body = "queryTradeNo=" + encode(tradeNo.trim());
        String response;
        try {
            String sign = client.rsaSign(body);
            response = client.send(body, sign);
        } catch (RuntimeException e) {
            throw new PaymentException("建行查询失败: " + e.getMessage(), e);
        }
        return parseResponse(response);
    }

    public String bankCode() {
        return "CCB";
    }

    private PaymentResult parseResponse(String response) {
        if (response == null || response.trim().isEmpty()) {
            throw new PaymentException("建行返回空报文");
        }
        Map<String, String> values = new LinkedHashMap<String, String>();
        String[] pairs = response.split(";");
        for (String pair : pairs) {
            if (pair.trim().isEmpty()) {
                continue;
            }
            int eq = pair.indexOf('=');
            if (eq <= 0) {
                throw new PaymentException("建行响应格式非法: " + response);
            }
            values.put(pair.substring(0, eq).trim(), pair.substring(eq + 1).trim());
        }
        String code = values.get("code");
        if (code == null) {
            throw new PaymentException("建行响应缺少 code: " + response);
        }
        String message = values.get("msg");
        String tradeNo = values.get("tradeNo");
        if ("SUCCESS".equalsIgnoreCase(code)) {
            return PaymentResult.ok(tradeNo);
        }
        return PaymentResult.fail(code, message == null ? "" : message);
    }

    private static void requireRequest(PaymentRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("PaymentRequest 不能为空");
        }
        if (req.getOrderNo() == null || req.getOrderNo().trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (req.getAmount() == null || req.getAmount().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("付款金额必须大于 0");
        }
        if (req.getPayeeAccount() == null || req.getPayeeAccount().trim().isEmpty()) {
            throw new IllegalArgumentException("payeeAccount 不能为空");
        }
    }

    private static String encode(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("%", "%25").replace("&", "%26").replace("=", "%3D");
    }
}
