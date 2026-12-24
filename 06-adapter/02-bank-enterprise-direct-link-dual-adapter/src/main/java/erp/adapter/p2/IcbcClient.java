package erp.adapter.p2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** 工行 SDK（模拟，不能修改）。报文使用 XML，金额单位为分。 */
public class IcbcClient {
    public String submit(String xml) {
        if (xml == null || xml.trim().isEmpty()) {
            return "<response><retCode>9999</retCode><retMsg>空报文</retMsg></response>";
        }
        if (xml.contains("<queryTradeNo>")) {
            String tradeNo = tag(xml, "queryTradeNo");
            return "<response><retCode>0000</retCode><retMsg>查询成功</retMsg><bankTradeNo>"
                    + tradeNo + "</bankTradeNo></response>";
        }
        if (xml.contains("<amountFen>")) {
            String orderNo = tag(xml, "orderNo");
            String amountFen = tag(xml, "amountFen");
            return "<response><retCode>0000</retCode><retMsg>支付成功</retMsg><bankTradeNo>ICBC-"
                    + orderNo + "</bankTradeNo><amountFen>" + amountFen
                    + "</amountFen></response>";
        }
        return "<response><retCode>9999</retCode><retMsg>缺少 amountFen</retMsg></response>";
    }

    public String sign(String xml) {
        return "MD5-" + Integer.toHexString(xml == null ? 0 : xml.hashCode());
    }

    private static String tag(String xml, String name) {
        Matcher m = Pattern.compile("<" + name + ">(.*?)</" + name + ">", Pattern.DOTALL).matcher(xml);
        return m.find() ? m.group(1) : "";
    }
}
