package erp.adapter.p2;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** 银企直连双适配验收演示。 */
public class Demo {
    public static void main(String[] args) {
        final PaymentRequest req = new PaymentRequest("PO20261221001",
                new BigDecimal("100.00"), "6222020200112233445", "货款支付");

        final String[] icbcRequest = new String[1];
        IcbcClient capturingIcbc = new IcbcClient() {
            @Override
            public String submit(String xml) {
                icbcRequest[0] = xml;
                return super.submit(xml);
            }
        };
        PaymentGateway icbc = new IcbcAdapter(capturingIcbc);
        PaymentResult icbcResult = payThroughGateway(icbc, req);
        check(icbcResult.isSuccess(), "工行付款应成功");
        check(icbcResult.getBankTradeNo() != null
                && icbcResult.getBankTradeNo().startsWith("ICBC-"), "工行应返回 bankTradeNo");
        check(icbcRequest[0].contains("<amountFen>10000</amountFen>"),
                "100.00 元应换算为 10000 分");
        String fenText = extractTag(icbcRequest[0], "amountFen");
        BigDecimal backToYuan = new BigDecimal(fenText).movePointLeft(2);
        check(backToYuan.compareTo(req.getAmount()) == 0, "分反解回元应与原金额一致");

        final String[] ccbBody = new String[1];
        CcbClient capturingCcb = new CcbClient() {
            @Override
            public String send(String body, String sign) {
                ccbBody[0] = body;
                return super.send(body, sign);
            }
        };
        PaymentGateway ccb = new CcbAdapter(capturingCcb);
        PaymentResult ccbResult = payThroughGateway(ccb, req);
        check(ccbResult.isSuccess(), "建行付款应成功");
        check(ccbResult.getBankTradeNo() != null
                && ccbResult.getBankTradeNo().startsWith("CCB-"), "建行应返回 bankTradeNo");
        check(ccbBody[0].contains("amount=100.00"), "建行报文金额应按元为 100.00");

        PaymentResult icbcQuery = icbc.query(icbcResult.getBankTradeNo());
        PaymentResult ccbQuery = ccb.query(ccbResult.getBankTradeNo());
        check(icbcQuery.isSuccess() && ccbQuery.isSuccess(), "两家查询都应成功");
        check(icbcQuery.getBankTradeNo() != null && ccbQuery.getBankTradeNo() != null,
                "查询结果应返回流水号");

        CcbClient failClient = new CcbClient() {
            @Override
            public String send(String body, String sign) {
                return "code=FAIL;msg=银行余额不足;tradeNo=CCB-FAIL-001";
            }
        };
        PaymentResult failResult = new CcbAdapter(failClient).pay(req);
        check(!failResult.isSuccess(), "建行 FAIL 应返回 success=false");
        check("FAIL".equals(failResult.getCode()), "失败 code 应保留原文");
        check("银行余额不足".equals(failResult.getMessage()), "失败 message 应来自银行原文");

        IcbcClient brokenClient = new IcbcClient() {
            @Override
            public String submit(String xml) {
                throw new RuntimeException("网络超时");
            }
        };
        try {
            new IcbcAdapter(brokenClient).pay(req);
            throw new AssertionError("SDK 异常应包装成 PaymentException");
        } catch (PaymentException expected) {
            check(expected.getCause() != null
                    && expected.getMessage().contains("网络超时"), "PaymentException 应保留 cause 和消息");
        }

        System.out.println("ICBC: " + icbcResult);
        System.out.println("CCB : " + ccbResult);
        System.out.println("CCB FAIL: " + failResult);
        System.out.println("[PASS] 06-2 银企直连双适配全部验收项通过");
    }

    /** 同一段业务代码，只依赖 PaymentGateway。 */
    private static PaymentResult payThroughGateway(PaymentGateway gateway, PaymentRequest req) {
        System.out.println("通过网关 [" + gateway.bankCode() + "] 发起付款: " + req.getOrderNo());
        return gateway.pay(req);
    }

    private static String extractTag(String xml, String tag) {
        Matcher matcher = Pattern.compile("<" + tag + ">(.*?)</" + tag + ">").matcher(xml);
        return matcher.find() ? matcher.group(1) : "";
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
