package erp.observer.p2;

import java.util.Arrays;
import java.util.List;

/** 安全库存告警与三级升级验收演示。 */
public class Demo {
    private static final long MINUTE = 60L * 1000L;

    public static void main(String[] args) {
        testEscalation();
        testNightShiftUnregister();
        testSupportsFiltering();
        testValidation();
        System.out.println("[PASS] 19-2 安全库存告警与三级升级全部验收项通过");
    }

    private static void testEscalation() {
        AlertDispatcher dispatcher = new AlertDispatcher();
        // 故意乱序注册，验证按 priority 排序
        dispatcher.register(new CallObserver());
        dispatcher.register(new InAppObserver());
        dispatcher.register(new SmsObserver());
        check(channels(dispatcher).equals(Arrays.asList("IN_APP", "SMS", "CALL")),
                "观察者应按优先级排序: " + channels(dispatcher));

        AlertCenter center = new AlertCenter(dispatcher);
        StockAlert alert = new StockAlert("M001", "WH01", 4, 10, 0L); // 缺口60%
        center.raise(alert);
        check(center.pendingCount() == 1, "低于安全库存应进入待处理");

        center.escalate(0L);
        check(center.getLastTriggeredChannels().equals(Arrays.asList("M001@WH01:IN_APP")),
                "t=0 应只发站内，实际=" + center.getLastTriggeredChannels());
        check(alert.isNotified("IN_APP") && !alert.isNotified("SMS") && !alert.isNotified("CALL"),
                "t=0 仅站内通道标记已通知");
        System.out.println("t=0 触发: " + center.getLastTriggeredChannels());

        center.escalate(6L * MINUTE);
        check(center.getLastTriggeredChannels().equals(Arrays.asList("M001@WH01:SMS")),
                "t=6 分钟应发短信，实际=" + center.getLastTriggeredChannels());
        check(alert.isNotified("SMS") && !alert.isNotified("CALL"),
                "t=6 分钟短信已发、电话未到时间");
        System.out.println("t=6 分钟触发: " + center.getLastTriggeredChannels());

        center.escalate(16L * MINUTE);
        check(center.getLastTriggeredChannels().equals(Arrays.asList("M001@WH01:CALL")),
                "t=16 分钟应打电话，实际=" + center.getLastTriggeredChannels());
        check(alert.getNotifiedChannels().size() == 3, "三个通道都应恰好通知一次");
        System.out.println("t=16 分钟触发: " + center.getLastTriggeredChannels());

        center.escalate(17L * MINUTE);
        check(center.getLastTriggeredChannels().isEmpty(),
                "同一通道对同一告警只发一次，实际=" + center.getLastTriggeredChannels());
        System.out.println("[PASS] 0→6→16 分钟升级，通道不重复发送");
    }

    private static void testNightShiftUnregister() {
        AlertDispatcher dispatcher = new AlertDispatcher();
        dispatcher.register(new InAppObserver());
        dispatcher.register(new SmsObserver());
        dispatcher.register(new CallObserver());
        dispatcher.unregister("SMS");
        check(channels(dispatcher).equals(Arrays.asList("IN_APP", "CALL")),
                "unregister(SMS) 后应只剩 IN_APP/CALL: " + channels(dispatcher));

        AlertCenter center = new AlertCenter(dispatcher);
        StockAlert alert = new StockAlert("M002", "WH01", 4, 10, 0L);
        center.raise(alert);
        center.escalate(0L);
        check(center.getLastTriggeredChannels().equals(Arrays.asList("M002@WH01:IN_APP")),
                "站内应在 t=0 触发");
        center.escalate(6L * MINUTE);
        check(center.getLastTriggeredChannels().isEmpty(),
                "SMS 已注销，t=6 分钟不应触发任何通道");
        check(!alert.isNotified("SMS"), "SMS 不应被标记已通知");
        center.escalate(16L * MINUTE);
        check(center.getLastTriggeredChannels().equals(Arrays.asList("M002@WH01:CALL")),
                "电话仍应在 t=16 分钟触发");
        System.out.println("[PASS] 夜班注销 SMS 后不再触发短信用例");
    }

    private static void testSupportsFiltering() {
        AlertDispatcher dispatcher = new AlertDispatcher();
        dispatcher.register(new InAppObserver());
        dispatcher.register(new SmsObserver());
        dispatcher.register(new CallObserver());
        AlertCenter center = new AlertCenter(dispatcher);

        // 缺口恰好 20%：短信要求严格超过 20%，电话要求超过 50%
        StockAlert mild = new StockAlert("M003", "WH02", 8, 10, 0L);
        center.raise(mild);
        center.escalate(0L);
        check(center.getLastTriggeredChannels().equals(Arrays.asList("M003@WH02:IN_APP")),
                "20% 缺口 t=0 应只发站内");
        center.escalate(16L * MINUTE);
        check(center.getLastTriggeredChannels().isEmpty(),
                "20% 缺口不满足短信>20%与电话>50%，不应升级");
        check(!mild.isNotified("SMS") && !mild.isNotified("CALL"),
                "不满足 supports 的通道不应被标记");

        // 不低于安全库存：不进入待处理
        int before = center.pendingCount();
        center.raise(new StockAlert("M004", "WH02", 12, 10, 0L));
        check(center.pendingCount() == before, "高于安全库存不应进入待处理");
        System.out.println("[PASS] supports 条件过滤与安全库存判断");
    }

    private static void testValidation() {
        AlertDispatcher dispatcher = new AlertDispatcher();
        try {
            dispatcher.register(null);
            throw new AssertionError("register(null) 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new StockAlert("", "WH01", 1, 10, 0L);
            throw new AssertionError("空物料应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new AlertCenter(null);
            throw new AssertionError("null dispatcher 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        List<StockObserver> ordered = dispatcher.ordered();
        try {
            ordered.add(new InAppObserver());
            throw new AssertionError("ordered() 应返回只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
    }

    private static List<String> channels(AlertDispatcher dispatcher) {
        java.util.List<String> result = new java.util.ArrayList<String>();
        for (StockObserver observer : dispatcher.ordered()) {
            result.add(observer.channel());
        }
        return result;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
