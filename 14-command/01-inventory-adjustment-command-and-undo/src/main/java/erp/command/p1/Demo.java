package erp.command.p1;

/** 库存调整命令与撤销验收演示。 */
public class Demo {
    public static void main(String[] args) {
        StockReceiver receiver = new StockReceiver();
        CommandInvoker invoker = new CommandInvoker();

        // +3、+10、-5：三次后 108，撤销后两次后回到 103
        invoker.execute(new AdjustStockCommand(receiver, "M001", 3, "张三"));
        printStep("执行 +3", receiver, invoker);
        invoker.execute(new AdjustStockCommand(receiver, "M001", 10, "李四"));
        printStep("执行 +10", receiver, invoker);
        invoker.execute(new AdjustStockCommand(receiver, "M001", -5, "王五"));
        printStep("执行 -5", receiver, invoker);
        check(receiver.get("M001") == 108, "三次调整后库存应为 108");

        check(invoker.undoLast(), "第一次撤销应成功");
        printStep("撤销最后一次 -5", receiver, invoker);
        check(receiver.get("M001") == 113, "撤销 -5 后应为 113");
        check(invoker.undoLast(), "第二次撤销应成功");
        printStep("撤销 +10", receiver, invoker);
        check(receiver.get("M001") == 103, "两次撤销后库存应为 103");

        // 剩余历史是 +3；再撤销一次回到 100，再撤销栈空返回 false
        check(invoker.undoLast(), "第三次撤销应成功");
        check(receiver.get("M001") == 100, "全部撤销后应回到 100");
        check(!invoker.undoLast(), "栈空时 undoLast 应返回 false 而不抛异常");

        // undo 必须用记录的前值恢复，不能被中间外部调整干扰
        StockReceiver receiver2 = new StockReceiver();
        AdjustStockCommand cmd = new AdjustStockCommand(receiver2, "M001", 5, "测试员");
        cmd.execute();
        check(receiver2.get("M001") == 105, "执行 +5 后应为 105");
        receiver2.adjust("M001", 20); // 外部改动到 125
        cmd.undo();
        check(receiver2.get("M001") == 100,
                "undo 应恢复到记录的 before=100，而不是用 -delta 得到 120");
        System.out.println("[PASS] undo 使用执行前快照恢复: 125 -> 100");

        // 执行失败的命令不入栈
        int historyBefore = invoker.history().size();
        try {
            invoker.execute(new AdjustStockCommand(receiver, "M001", -1000, "失败者"));
            throw new AssertionError("库存不足应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("库存不能为负"), "异常应说明库存不能为负");
        }
        check(invoker.history().size() == historyBefore, "执行失败的命令不应进入历史");
        System.out.println("[PASS] 失败命令不入历史栈");
        System.out.println("[PASS] 14-1 库存调整命令与撤销全部验收项通过");
    }

    private static void printStep(String label, StockReceiver receiver, CommandInvoker invoker) {
        System.out.println(label + " | 库存=" + receiver.get("M001")
                + " | history=" + invoker.history());
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
