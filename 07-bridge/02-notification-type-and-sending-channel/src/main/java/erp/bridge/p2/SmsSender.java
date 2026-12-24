package erp.bridge.p2;

/** 短信渠道：超过 70 字截断并告警，收件人必须是 11 位数字。 */
public class SmsSender implements MessageSender {
    private static final int MAX_LENGTH = 70;
    private String lastBody;

    public boolean send(String to, String subject, String body) {
        if (to == null || !to.matches("\\d{11}")) {
            System.out.println("[SMS-FAIL] 手机号非法: " + to);
            return false;
        }
        String bodyText = body == null ? "" : body;
        boolean truncated = bodyText.length() > MAX_LENGTH;
        if (truncated) {
            bodyText = bodyText.substring(0, MAX_LENGTH);
        }
        this.lastBody = bodyText;
        System.out.println("[SMS] to=" + to + ", subject=" + subject + ", body=" + bodyText);
        if (truncated) {
            System.out.println("[SMS-WARN] 正文超过 " + MAX_LENGTH + " 字，已截断");
        }
        return true;
    }

    public String channel() {
        return "SMS";
    }

    public String getLastBody() {
        return lastBody;
    }
}
