package erp.bridge.p2;

/** 邮件渠道：正文原样发送。 */
public class EmailSender implements MessageSender {
    public boolean send(String to, String subject, String body) {
        if (to == null || !to.contains("@")) {
            System.out.println("[EMAIL-FAIL] 收件人非法: " + to);
            return false;
        }
        System.out.println("[EMAIL] to=" + to + ", subject=" + subject + ", body=" + body);
        return true;
    }

    public String channel() {
        return "EMAIL";
    }
}
