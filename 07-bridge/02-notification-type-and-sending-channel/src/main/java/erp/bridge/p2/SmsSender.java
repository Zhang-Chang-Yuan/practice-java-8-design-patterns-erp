package erp.bridge.p2;

/**
 * 短信渠道
 */
public class SmsSender implements MessageSender {
    public boolean send(String to, String subject, String body) {
        // TODO: 超 70 字截断并打印警告；收件人非 11 位数字返回 false
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String channel() {
        // TODO: 返回 SMS
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
