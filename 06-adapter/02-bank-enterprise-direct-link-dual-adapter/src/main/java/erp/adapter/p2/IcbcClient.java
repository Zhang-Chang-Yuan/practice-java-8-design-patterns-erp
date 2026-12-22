package erp.adapter.p2;

/**
 * 工行 SDK（模拟，不能改）
 */
public class IcbcClient {
    public String submit(String xml) {
        // TODO: 模拟：xml 里含 amountFen 就返回含 <retCode>0000</retCode> 的报文，否则返回 9999
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String sign(String xml) {
        // TODO: 返回 md5 摘要（可以用 Integer.toHexString(xml.hashCode()) 模拟）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
