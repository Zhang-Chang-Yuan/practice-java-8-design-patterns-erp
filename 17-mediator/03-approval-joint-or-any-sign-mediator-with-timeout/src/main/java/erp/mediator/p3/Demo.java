package erp.mediator.p3;

import java.util.List;

/** 审批会签/或签中介者（含超时）验收演示。 */
public class Demo {
    public static void main(String[] args) {
        testCountersignRejected();
        testAnySignApproved();
        testCountersignTimeout();
        testAnySignTimeout();
        testValidation();
        System.out.println("[PASS] 17-3 审批会签/或签中介者全部验收项通过");
    }

    private static void testCountersignRejected() {
        long deadline = 1000L;
        CountersignMediator mediator = new CountersignMediator(deadline);
        Participant p1 = new Participant("P1", "张三");
        Participant p2 = new Participant("P2", "李四");
        Participant p3 = new Participant("P3", "王五");
        p1.request(mediator);
        p2.request(mediator);
        p3.request(mediator);

        p1.decide(mediator, true, "同意");
        check("PENDING".equals(mediator.state()), "会签部分通过后仍应 PENDING");
        p2.decide(mediator, false, "预算不足");
        check("REJECTED".equals(mediator.state()), "会签任一人拒绝应立即 REJECTED");
        p3.decide(mediator, true, "同意");
        check("REJECTED".equals(mediator.state()), "冻结后后续决策不得改变会签结果");
        printTrail("会签 1 拒", mediator.trail());
        check(mediator.trail().toString().contains("李四")
                        && mediator.trail().toString().contains("REJECTED"),
                "轨迹应记录拒绝人及结果");
        try {
            mediator.trail().add("HACK");
            throw new AssertionError("trail() 应返回只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
    }

    private static void testAnySignApproved() {
        AnySignMediator mediator = new AnySignMediator(1000L);
        Participant p1 = new Participant("A1", "赵一");
        Participant p2 = new Participant("A2", "钱二");
        Participant p3 = new Participant("A3", "孙三");
        p1.request(mediator);
        p2.request(mediator);
        p3.request(mediator);

        p1.decide(mediator, false, "不同意");
        check("PENDING".equals(mediator.state()), "或签一人拒绝后仍应 PENDING");
        p2.decide(mediator, true, "同意");
        check("APPROVED".equals(mediator.state()), "或签任一人通过应立即 APPROVED");
        p3.decide(mediator, false, "不同意");
        check("APPROVED".equals(mediator.state()), "冻结后后续拒绝不得改变或签结果");
        printTrail("或签 1 通", mediator.trail());
    }

    private static void testCountersignTimeout() {
        long deadline = 5000L;
        CountersignMediator mediator = new CountersignMediator(deadline);
        Participant p1 = new Participant("T1", "甲");
        Participant p2 = new Participant("T2", "乙");
        Participant p3 = new Participant("T3", "丙");
        p1.request(mediator);
        p2.request(mediator);
        p3.request(mediator);
        p1.decide(mediator, true, "同意");

        mediator.timeout(deadline);
        check("PENDING".equals(mediator.state()), "未超过 deadline 不应触发超时");
        check(p2.getDecision() == Decision.PENDING, "未超时参与者应保持未决");

        mediator.timeout(deadline + 1);
        check(p2.getDecision() == Decision.TIMEOUT && p3.getDecision() == Decision.TIMEOUT,
                "超时后未决者应标记 TIMEOUT");
        check(p1.getDecision() == Decision.APPROVED, "已决策者不应被超时覆盖");
        check("REJECTED".equals(mediator.state()), "会签超时后结果应变为 REJECTED");

        mediator.timeout(deadline + 100);
        check("REJECTED".equals(mediator.state()), "冻结后再次超时不应改写结果");
        printTrail("会签超时", mediator.trail());
        check(mediator.trail().toString().contains("T2")
                        && mediator.trail().toString().contains("TIMEOUT"),
                "轨迹应记录超时参与者");
    }

    private static void testAnySignTimeout() {
        long deadline = 7000L;
        AnySignMediator mediator = new AnySignMediator(deadline);
        Participant p1 = new Participant("AT1", "丁");
        Participant p2 = new Participant("AT2", "戊");
        p1.request(mediator);
        p2.request(mediator);
        mediator.timeout(deadline + 1);
        check(p1.getDecision() == Decision.TIMEOUT && p2.getDecision() == Decision.TIMEOUT,
                "或签超时应标记所有未决者 TIMEOUT");
        check("REJECTED".equals(mediator.state()),
                "或签全部超时/拒绝后应 REJECTED");
        printTrail("或签超时", mediator.trail());
    }

    private static void testValidation() {
        CountersignMediator mediator = new CountersignMediator(1000L);
        Participant p1 = new Participant("D1", "甲");
        p1.request(mediator);
        try {
            new Participant("D1", "重复").request(mediator);
            throw new AssertionError("重复加入应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("D1"), "异常应包含重复 id");
        }
        p1.decide(mediator, true, "同意");
        try {
            p1.decide(mediator, false, "再投");
            throw new AssertionError("同一参与者重复决策应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("甲"), "异常应说明参与者已决策");
        }
        try {
            new Participant("D2", "乙").request(null);
            throw new AssertionError("null mediator 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            Decision.nameOf(99);
            throw new AssertionError("未知决策码应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
    }

    private static void printTrail(String label, List<String> trail) {
        System.out.println("--- 轨迹: " + label + " ---");
        for (String line : trail) {
            System.out.println("  " + line);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
