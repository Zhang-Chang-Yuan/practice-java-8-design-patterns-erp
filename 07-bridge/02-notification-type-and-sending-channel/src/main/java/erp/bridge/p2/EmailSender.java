package erp.bridge.p2;

/**
 * 邮件渠道
 */
public class EmailSender implements MessageSender {
    public boolean send(String to, String subject, String body) {
        // TODO: 打印 [EMAIL] to/subject/body，返回 true
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String channel() {
        // TODO: 返回 EMAIL
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
