package erp.bridge.p2;

/** 企业微信渠道（新增渠道只需新增本类并注册，通知类无需修改）。 */
public class WecomSender implements MessageSender {
    public boolean send(String to, String subject, String body) {
        if (to == null || to.trim().isEmpty()) {
            System.out.println("[WECOM-FAIL] 接收人不能为空");
            return false;
        }
        System.out.println("[WECOM] to=" + to + ", subject=" + subject + ", body=" + body);
        return true;
    }

    public String channel() {
        return "WECOM";
    }
}
