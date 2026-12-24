package erp.memento.p2;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** 月结前自动快照与失败回滚验收演示。 */
public class Demo {
    public static void main(String[] args) {
        testFailureRollback();
        testSuccessKeepsSnapshot();
        testCaretakerCapacity();
        testValidation();
        System.out.println("[PASS] 18-2 月结前自动快照与失败回滚全部验收项通过");
    }

    private static void testFailureRollback() {
        Ledger ledger = new Ledger();
        ledger.post("1001-现金", new BigDecimal("1000.00"));
        ledger.post("2202-应付", new BigDecimal("-300.00"));
        SnapshotManager manager = new SnapshotManager();
        MonthEndRunner runner = new MonthEndRunner(ledger, manager);

        boolean ok = runner.run("2026-12", true);
        check(!ok, "第 3 步失败时 run 应返回 false");
        LedgerMemento snapshot = manager.get("PRE-2026-12");
        check(snapshot != null, "失败时执行前快照仍应保留");
        check(ledger.view().size() == snapshot.getBalances().size(),
                "回滚后不应残留失败步骤新增科目");
        for (Map.Entry<String, BigDecimal> entry : snapshot.getBalances().entrySet()) {
            BigDecimal current = ledger.balanceOf(entry.getKey());
            check(current.compareTo(entry.getValue()) == 0,
                    "科目 " + entry.getKey() + " 未回滚: 快照=" + entry.getValue()
                            + ", 当前=" + current);
            System.out.println("对比科目 " + entry.getKey() + ": 快照="
                    + entry.getValue().toPlainString() + ", 回滚后="
                    + current.toPlainString() + " [一致]");
        }
        check(ledger.getVersion() == snapshot.getVersion(),
                "回滚后 version 应等于快照版本");
        check(runner.getLastVersionBeforeRollback() > ledger.getVersion(),
                "回滚前 version 应大于回滚后: before="
                        + runner.getLastVersionBeforeRollback()
                        + ", after=" + ledger.getVersion());
        System.out.println("版本回退: " + runner.getLastVersionBeforeRollback()
                + " -> " + ledger.getVersion()
                + "，快照账期=" + snapshot.getPeriod());
        System.out.println("月结日志: " + runner.getLogs());

        try {
            snapshot.getBalances().put("HACK", BigDecimal.ONE);
            throw new AssertionError("getBalances() 应返回不可修改视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
    }

    private static void testSuccessKeepsSnapshot() {
        Ledger ledger = new Ledger();
        ledger.post("1001-现金", new BigDecimal("1000.00"));
        ledger.post("2202-应付", new BigDecimal("-300.00"));
        SnapshotManager manager = new SnapshotManager();
        MonthEndRunner runner = new MonthEndRunner(ledger, manager);

        boolean ok = runner.run("2027-01", false);
        check(ok, "步骤全部成功时 run 应返回 true");
        LedgerMemento snapshot = manager.get("PRE-2027-01");
        check(snapshot != null, "成功时快照也应保留");
        check(snapshot.getBalances().get("1001-现金").compareTo(new BigDecimal("1000.00")) == 0,
                "快照应保存执行前余额");
        check(ledger.getVersion() > snapshot.getVersion(),
                "成功执行后版本应大于快照版本");
        check(ledger.balanceOf("计提费用").compareTo(new BigDecimal("-100.00")) == 0,
                "成功执行后应保留月结步骤余额");
        System.out.println("成功快照: " + snapshot);
        System.out.println("成功日志: " + runner.getLogs());
        System.out.println("成功快照 tags=" + manager.tags());
    }

    private static void testCaretakerCapacity() {
        SnapshotManager manager = new SnapshotManager();
        for (int i = 1; i <= 5; i++) {
            Map<String, BigDecimal> balances = new LinkedHashMap<String, BigDecimal>();
            balances.put("现金", new BigDecimal(String.valueOf(i)));
            manager.save("S" + i,
                    new LedgerMemento(balances, "P" + i, i, i));
        }
        check(manager.tags().size() == 3,
                "保存 5 次后只应保留 3 个快照，实际=" + manager.tags());
        check(manager.tags().equals(Arrays.asList("S3", "S4", "S5")),
                "应删除最旧 S1/S2，实际=" + manager.tags());
        check(manager.get("S1") == null && manager.get("S5") != null,
                "最旧快照应被删除，最新快照应存在");
        System.out.println("[PASS] Caretaker 容量上限 3，tags=" + manager.tags());
    }

    private static void testValidation() {
        try {
            new LedgerMemento(null, "2026-12", 1, 1L);
            throw new AssertionError("null balances 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new MonthEndRunner(null, new SnapshotManager());
            throw new AssertionError("null ledger 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        Ledger ledger = new Ledger();
        try {
            ledger.post("", BigDecimal.ONE);
            throw new AssertionError("空科目应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        SnapshotManager manager = new SnapshotManager();
        manager.save("X", new LedgerMemento(Collections.<String, BigDecimal>emptyMap(),
                "P", 1, 1L));
        try {
            manager.tags().add("HACK");
            throw new AssertionError("tags() 应返回只读列表");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
