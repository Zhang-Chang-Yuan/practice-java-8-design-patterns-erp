package erp.adapter.p2;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** 工行适配器：XML 组装、金额元→分、结果码翻译。 */
public class IcbcAdapter implements PaymentGateway {
    private final IcbcClient client;

    public IcbcAdapter() {
        this(new IcbcClient());
    }

    public IcbcAdapter(IcbcClient client) {
        this.client = Objects.requireNonNull(client, "client 不能为空");
    }

    public PaymentResult pay(PaymentRequest req) {
        requireRequest(req);
        // 工行按“分”传输：100.00 元 -> 10000 分
        int amountFen = toFen(req.getAmount());
        String paymentXml = "<payment>"
                + "<orderNo>" + xmlEscape(req.getOrderNo()) + "</orderNo>"
                + "<amountFen>" + amountFen + "</amountFen>"
                + "<payeeAccount>" + xmlEscape(req.getPayeeAccount()) + "</payeeAccount>"
                + "<memo>" + xmlEscape(req.getMemo()) + "</memo>"
                + "</payment>";
        String response;
        try {
            String sign = client.sign(paymentXml);
            String request = "<request>" + paymentXml + "<sign>" + xmlEscape(sign) + "</sign></request>";
            response = client.submit(request);
        } catch (RuntimeException e) {
            throw new PaymentException("工行提交失败: " + e.getMessage(), e);
        }
        return parseResponse(response);
    }

    public PaymentResult query(String tradeNo) {
        if (tradeNo == null || tradeNo.trim().isEmpty()) {
            throw new IllegalArgumentException("tradeNo 不能为空");
        }
        String queryXml = "<query><queryTradeNo>" + xmlEscape(tradeNo.trim())
                + "</queryTradeNo></query>";
        String response;
        try {
            String sign = client.sign(queryXml);
            response = client.submit("<request>" + queryXml + "<sign>"
                    + xmlEscape(sign) + "</sign></request>");
        } catch (RuntimeException e) {
            throw new PaymentException("工行查询失败: " + e.getMessage(), e);
        }
        return parseResponse(response);
    }

    public String bankCode() {
        return "ICBC";
    }

    private PaymentResult parseResponse(String response) {
        if (response == null || response.trim().isEmpty()) {
            throw new PaymentException("工行返回空报文");
        }
        String retCode = extractTag(response, "retCode");
        if (retCode == null) {
            throw new PaymentException("工行响应缺少 retCode: " + response);
        }
        String retMsg = extractTag(response, "retMsg");
        String bankTradeNo = extractTag(response, "bankTradeNo");
        if ("0000".equals(retCode)) {
            return PaymentResult.ok(bankTradeNo);
        }
        return PaymentResult.fail(retCode, retMsg == null ? "" : retMsg);
    }

    private static int toFen(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("付款金额必须大于 0: " + amount);
        }
        try {
            return amount.movePointRight(2).intValueExact();
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("工行金额最多两位小数且不能超出 int 范围: "
                    + amount.toPlainString(), e);
        }
    }

    private static void requireRequest(PaymentRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("PaymentRequest 不能为空");
        }
        if (req.getOrderNo() == null || req.getOrderNo().trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (req.getPayeeAccount() == null || req.getPayeeAccount().trim().isEmpty()) {
            throw new IllegalArgumentException("payeeAccount 不能为空");
        }
    }

    private static String extractTag(String xml, String tag) {
        Matcher matcher = Pattern.compile("<" + tag + ">(.*?)</" + tag + ">",
                Pattern.DOTALL).matcher(xml);
        if (!matcher.find()) {
            return null;
        }
        return xmlUnescape(matcher.group(1));
    }

    private static String xmlEscape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&apos;");
    }

    private static String xmlUnescape(String value) {
        return value.replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"")
                .replace("&apos;", "'").replace("&amp;", "&");
    }
}
