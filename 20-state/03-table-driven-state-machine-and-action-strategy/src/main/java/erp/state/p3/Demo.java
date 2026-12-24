package erp.state.p3;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

/** 表驱动状态机 + 动作策略验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        StateMachine machine = new StateMachine();
        registerStrategies(machine);
        machine.load(Paths.get("data/order-fsm.csv"));

        testPendingCancel(machine);
        testPaidCancelAndGuards(machine);
        testIllegalEvent(machine);
        testCsVOnlyExtension(machine);
        testUnknownActionAtLoad();
        testValidation(machine);
        System.out.println("[PASS] 20-3 表驱动状态机与动作策略全部验收项通过");
    }

    private static void registerStrategies(StateMachine machine) {
        machine.registerAction("releaseStock", new ReleaseStockAction());
        machine.registerAction("refund", new RefundAction());
        machine.registerAction("notify", new NotifyAction());
        machine.registerGuard("notShipped", new Guard() {
            public boolean test(TransitionContext ctx) {
                return !"true".equalsIgnoreCase(ctx.get("shipped"));
            }
        });
        machine.registerGuard("never", new Guard() {
            public boolean test(TransitionContext ctx) {
                return false;
            }
        });
    }

    private static void testPendingCancel(StateMachine machine) {
        TransitionContext ctx = new TransitionContext("SO-001", new BigDecimal("500.00"));
        String next = machine.fire("PENDING_PAY", "cancel", ctx);
        check("CANCELLED".equals(next), "待付款取消应到 CANCELLED，实际=" + next);
        check(ctx.getExecutedActions().equals(Arrays.asList("releaseStock")),
                "待付款取消应执行 releaseStock，实际=" + ctx.getExecutedActions());
        System.out.println("[场景1] PENDING_PAY --cancel--> " + next
                + ", actions=" + ctx.getExecutedActions());
    }

    private static void testPaidCancelAndGuards(StateMachine machine) {
        TransitionContext paidCancel = new TransitionContext("SO-002", new BigDecimal("1200.00"));
        paidCancel.put("shipped", "false");
        String next = machine.fire("PAID", "cancel", paidCancel);
        check("CANCELLED".equals(next), "已付款取消应到 CANCELLED");
        check(paidCancel.getExecutedActions().equals(Arrays.asList("refund")),
                "已付款取消应执行 refund，实际=" + paidCancel.getExecutedActions());
        System.out.println("[场景2] PAID --cancel--> " + next
                + ", actions=" + paidCancel.getExecutedActions());

        // guard notShipped 失败：已发货标记时拒绝取消，且 action 不执行
        TransitionContext blocked = new TransitionContext("SO-003", new BigDecimal("1200.00"));
        blocked.put("shipped", "true");
        try {
            machine.fire("PAID", "cancel", blocked);
            throw new AssertionError("guard notShipped 应拒绝转换");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("guard")
                            && expected.getMessage().contains("notShipped"),
                    "失败消息应说明 guard 失败: " + expected.getMessage());
            check(blocked.getExecutedActions().isEmpty(),
                    "guard 失败时不能执行 action");
            System.out.println("[守卫拒绝] " + expected.getMessage());
        }

        // guard=never 的转换被拒绝
        TransitionContext neverCtx = new TransitionContext("SO-004", new BigDecimal("300.00"));
        try {
            machine.fire("SHIPPED", "cancel", neverCtx);
            throw new AssertionError("guard=never 应拒绝转换");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("guard")
                            && expected.getMessage().contains("never"),
                    "失败消息应说明 guard=never: " + expected.getMessage());
            check(neverCtx.getExecutedActions().isEmpty(),
                    "guard=never 时不能执行 action");
            System.out.println("[never 守卫] " + expected.getMessage());
        }
    }

    private static void testIllegalEvent(StateMachine machine) {
        TransitionContext ctx = new TransitionContext("SO-005", new BigDecimal("100.00"));
        try {
            machine.fire("PENDING_PAY", "ship", ctx);
            throw new AssertionError("待付款 ship 应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("PENDING_PAY")
                            && expected.getMessage().contains("ship")
                            && expected.getMessage().contains("pay")
                            && expected.getMessage().contains("cancel"),
                    "非法事件异常应说明当前状态与可用事件: " + expected.getMessage());
            System.out.println("[非法事件] " + expected.getMessage());
        }
    }

    private static void testCsVOnlyExtension(StateMachine machine) throws Exception {
        Path base = Paths.get("data/order-fsm.csv");
        String csv = new String(Files.readAllBytes(base), StandardCharsets.UTF_8);
        // 仅追加 CSV 行，不改任何 Java 状态类/动作类，新增 PARTIAL_SHIPPED 状态
        String extended = csv
                + "\nPAID,split,PARTIAL_SHIPPED,,notify"
                + "\nPARTIAL_SHIPPED,ship,SHIPPED,,notify\n";
        Path temp = Paths.get("target", "order-fsm-extended-demo.csv");
        Files.createDirectories(temp.toAbsolutePath().getParent());
        Files.write(temp, extended.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        try {
            StateMachine extendedMachine = new StateMachine();
            registerStrategies(extendedMachine);
            extendedMachine.load(temp);
            TransitionContext ctx = new TransitionContext("SO-EXT", new BigDecimal("800.00"));
            String mid = extendedMachine.fire("PAID", "split", ctx);
            check("PARTIAL_SHIPPED".equals(mid), "CSV 扩展状态应可到达 PARTIAL_SHIPPED");
            String end = extendedMachine.fire(mid, "ship", ctx);
            check("SHIPPED".equals(end), "CSV 扩展状态应可继续转到 SHIPPED");
            check(ctx.getExecutedActions().equals(Arrays.asList("notify", "notify")),
                    "扩展转换动作应执行 notify 两次");
            System.out.println("[CSV 扩展] PAID --split--> " + mid
                    + " --ship--> " + end + ", actions=" + ctx.getExecutedActions());
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private static void testUnknownActionAtLoad() throws Exception {
        Path temp = Paths.get("target", "order-fsm-bad-action-demo.csv");
        Files.createDirectories(temp.toAbsolutePath().getParent());
        Files.write(temp, Arrays.asList("A,e,B,,badAction"), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        try {
            StateMachine bad = new StateMachine();
            bad.registerAction("notify", new NotifyAction());
            bad.load(temp);
            throw new AssertionError("CSV 未注册 action 应在 load 阶段被发现");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("badAction")
                            && expected.getMessage().contains("未注册 action"),
                    "加载阶段错误应指出 action 名: " + expected.getMessage());
            System.out.println("[加载校验] " + expected.getMessage());
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private static void testValidation(StateMachine machine) {
        check(machine.eventsOf("PENDING_PAY").contains("pay")
                        && machine.eventsOf("PENDING_PAY").contains("cancel"),
                "eventsOf(PENDING_PAY) 应包含 pay/cancel");
        check(machine.eventsOf("UNKNOWN_STATE").isEmpty(),
                "未知状态可用事件应为空");
        try {
            machine.fire("PENDING_PAY", "pay", null);
            throw new AssertionError("null context 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new Transition("", "e", "T", "", "");
            throw new AssertionError("空 from 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
