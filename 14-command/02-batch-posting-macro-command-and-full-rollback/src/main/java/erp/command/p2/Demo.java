package erp.command.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** 批量过账宏命令与整体回滚验收演示。 */
public class Demo {
    public static void main(String[] args) {
        testBatchRollback();
        testReplayIdempotent();
        testMacroUndoReverse();
        System.out.println("[PASS] 14-2 批量过账宏命令与整体回滚全部验收项通过");
    }

    private static void testBatchRollback() {
        Ledger ledger = new Ledger();
        List<Command> commands = Arrays.<Command>asList(
                new PostVoucherCommand(ledger, new Voucher("V-001", "采购入库", new BigDecimal("100.00"))),
                new PostVoucherCommand(ledger, new Voucher("V-002", "销售出库", new BigDecimal("200.00"))),
                new PostVoucherCommand(ledger, new Voucher("V-003", "费用报销", new BigDecimal("300.00"))),
                new PostVoucherCommand(ledger, new Voucher("V-002", "重复凭证号", new BigDecimal("400.00"))),
                new PostVoucherCommand(ledger, new Voucher("V-005", "不应执行", new BigDecimal("500.00"))));

        BatchInvoker invoker = new BatchInvoker();
        boolean ok = invoker.runAll(commands);
        check(!ok, "第 4 张凭证重复时应返回 false");
        check(ledger.size() == 0, "整体回滚后账套应为空，实际=" + ledger.voucherNos());

        List<String> logs = invoker.logs();
        for (String line : logs) {
            System.out.println("  " + line);
        }
        int rollback3 = indexOfPrefix(logs, "ROLLBACK 过账[V-003]");
        int rollback2 = indexOfPrefix(logs, "ROLLBACK 过账[V-002]");
        int rollback1 = indexOfPrefix(logs, "ROLLBACK 过账[V-001]");
        check(rollback3 >= 0 && rollback2 > rollback3 && rollback1 > rollback2,
                "回滚日志顺序必须为 3→2→1，实际下标=" + rollback3 + "," + rollback2 + "," + rollback1);
        check(logs.toString().contains("凭证号重复") && logs.toString().contains("V-002"),
                "失败日志必须保留原始原因和凭证号");
        System.out.println("[PASS] 第 4 张重复触发失败，逆序回滚 3→2→1，账套为空");
    }

    private static void testReplayIdempotent() {
        Ledger ledger = new Ledger();
        List<Command> commands = Arrays.<Command>asList(
                new PostVoucherCommand(ledger, new Voucher("V-101", "凭证101", new BigDecimal("10.00"))),
                new PostVoucherCommand(ledger, new Voucher("V-102", "凭证102", new BigDecimal("20.00"))),
                new PostVoucherCommand(ledger, new Voucher("V-103", "凭证103", new BigDecimal("30.00"))));
        BatchInvoker invoker = new BatchInvoker();
        check(invoker.runAll(commands), "唯一凭证批量过账应成功");
        check(ledger.size() == 3, "账套应有 3 张凭证");

        invoker.replay();
        invoker.replay();
        check(ledger.size() == 3, "两次 replay 后账套仍应为 3，不应翻倍");
        check(ledger.voucherNos().size() == 3, "凭证号集合不应变化");
        boolean sawSkipped = false;
        for (String line : invoker.logs()) {
            if (line.startsWith("REPLAY-SKIPPED") && line.contains("凭证号重复")) {
                sawSkipped = true;
            }
        }
        check(sawSkipped, "replay 应记录幂等跳过原因");
        System.out.println("[PASS] replay 两次后账套仍为 " + ledger.voucherNos());
    }

    private static void testMacroUndoReverse() {
        final List<String> trace = new ArrayList<String>();
        MacroCommand macro = new MacroCommand()
                .add(new RecordingCommand("A", trace))
                .add(new RecordingCommand("B", trace))
                .add(new RecordingCommand("C", trace));
        check(macro.description().contains("3"), "宏命令描述应包含命令条数");
        macro.execute();
        check(trace.equals(Arrays.asList("EXEC:A", "EXEC:B", "EXEC:C")),
                "宏命令 execute 应顺序执行: " + trace);
        macro.undo();
        check(trace.equals(Arrays.asList(
                        "EXEC:A", "EXEC:B", "EXEC:C", "UNDO:C", "UNDO:B", "UNDO:A")),
                "宏命令 undo 应逆序执行: " + trace);
        System.out.println("[PASS] 宏命令执行/撤销顺序: " + trace);
    }

    private static int indexOfPrefix(List<String> logs, String prefix) {
        for (int i = 0; i < logs.size(); i++) {
            if (logs.get(i).startsWith(prefix)) {
                return i;
            }
        }
        return -1;
    }

    private static final class RecordingCommand implements Command {
        private final String name;
        private final List<String> trace;

        RecordingCommand(String name, List<String> trace) {
            this.name = name;
            this.trace = trace;
        }

        public void execute() {
            trace.add("EXEC:" + name);
        }

        public void undo() {
            trace.add("UNDO:" + name);
        }

        public String description() {
            return "记录命令-" + name;
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
