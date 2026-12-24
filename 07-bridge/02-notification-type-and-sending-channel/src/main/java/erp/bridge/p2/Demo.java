package erp.bridge.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 通知类型 x 发送渠道桥接验收演示。 */
public class Demo {
    public static void main(String[] args) {
        NotificationCenter center = new NotificationCenter();
        center.register(new EmailSender());
        center.register(new SmsSender());
        center.register(new WecomSender());
        center.loadRules();
        check(center.ruleCount() == 5, "规则文件应有 5 条 notification-channel 规则");

        List<Notification> notifications = Arrays.<Notification>asList(
                new ApprovalTodoNotification("AP20261221001", "张经理"),
                new StockAlertNotification("ST20261221002", "M001", new BigDecimal("30")),
                new ReconDiffNotification("RC20261221003", "华东机械", new BigDecimal("120.50")));

        Map<String, String> receivers = new LinkedHashMap<String, String>();
        receivers.put("EMAIL", "finance@example.com");
        receivers.put("SMS", "13800138000");
        receivers.put("WECOM", "warehouse-bot");

        int[] result = center.dispatch(notifications, receivers);
        check(result[0] == 5 && result[1] == 0,
                "首次派发应为 5 成功 0 失败，实际=" + Arrays.toString(result));
        check(result[0] + result[1] == center.ruleCount(), "成功+失败应等于规则条数");

        // 同一份 ApprovalTodoNotification 同时命中 EMAIL 与 SMS 两行规则
        int[] single = center.dispatch(
                Arrays.<Notification>asList(new ApprovalTodoNotification("AP-ONE", "李经理")),
                receivers);
        check(single[0] == 2, "同一通知应同时通过邮件和短信渠道发送");

        // 短信正文超过 70 字应截断并打印警告
        final SmsSender sms = new SmsSender();
        StringBuilder longBody = new StringBuilder();
        for (int i = 0; i < 80; i++) {
            longBody.append('测');
        }
        check(sms.send("13800138000", "长短信测试", longBody.toString()), "合法手机号应发送成功");
        check(sms.getLastBody().length() == 70, "短信正文应被截断到 70 字");

        // 失败分支：非法短信接收人导致失败，但其余渠道继续发送
        Map<String, String> badReceivers = new LinkedHashMap<String, String>(receivers);
        badReceivers.put("SMS", "12345");
        int[] failed = center.dispatch(notifications, badReceivers);
        check(failed[0] == 3 && failed[1] == 2,
                "非法短信收件人应产生 3 成功 2 失败，实际=" + Arrays.toString(failed));
        check(failed[0] + failed[1] == center.ruleCount(), "失败场景总数仍应等于规则条数");

        System.out.println("首次派发结果: 成功=" + result[0] + ", 失败=" + result[1]);
        System.out.println("失败场景结果: 成功=" + failed[0] + ", 失败=" + failed[1]);
        System.out.println("[PASS] 07-2 通知类型与发送渠道桥接全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
