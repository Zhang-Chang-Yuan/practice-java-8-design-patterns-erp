package erp.command.p3;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

/** 跨系统 Saga 补偿与断点续跑验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        testFailureAndReverseCompensation();
        testIdempotentCompensation();
        testResumeFromStuckDoneLog();
        testSuccessAndMissingLog();
        System.out.println("[PASS] 14-3 跨系统 Saga 补偿与断点续跑全部验收项通过");
    }

    private static void testFailureAndReverseCompensation() {
        DeductStockCommand stock = new DeductStockCommand();
        ReserveCreditCommand credit = new ReserveCreditCommand(true); // 第 2 步失败
        CreateReceivableCommand receivable = new CreateReceivableCommand();
        SagaExecutor executor = new SagaExecutor()
                .add(stock).add(credit).add(receivable);

        boolean ok = executor.run("S001");
        check(!ok, "第 2 步失败时 run 应返回 false，而不是抛异常");
        check(stock.getStock() == 10, "第 1 步库存应被补偿回 10，实际=" + stock.getStock());
        check(credit.getCredit().compareTo(new java.math.BigDecimal("10000.00")) == 0,
                "失败步骤不应改变信用额度");

        List<String> log = executor.readLog("S001");
        for (String line : log) {
            System.out.println("  " + line);
            String[] parts = line.split("\\|", -1);
            check(parts.length == 4, "日志每行必须能被 split(\\|) 拆成 4 段: " + line);
        }
        int done = indexOfPrefix(log, "1|STEP_DEDUCT_STOCK|DONE|");
        int failed = indexOfPrefix(log, "2|STEP_RESERVE_CREDIT|FAILED|");
        int compensated = indexOfPrefix(log, "1|STEP_DEDUCT_STOCK|COMPENSATED|");
        check(done >= 0, "日志应包含第 1 步 DONE");
        check(failed > done, "日志应包含第 2 步 FAILED");
        check(compensated > failed, "第 1 步 COMPENSATED 应在失败之后，日志可见 DONE→COMPENSATED");
        System.out.println("[PASS] 第 2 步失败，第 1 步逆序补偿，日志格式为 4 段");
    }

    private static void testIdempotentCompensation() {
        DeductStockCommand stock = new DeductStockCommand();
        stock.execute();
        check(stock.getStock() == 9, "执行后库存应为 9");
        stock.compensate();
        check(stock.getStock() == 10, "首次补偿后应回到 10");
        stock.compensate();
        check(stock.getStock() == 10, "重复补偿必须幂等，库存仍为 10");
        System.out.println("[PASS] 补偿命令重复调用两次结果一致");
    }

    private static void testResumeFromStuckDoneLog() throws Exception {
        // 模拟上次进程卡在 DONE 尚未补偿：命令对象已执行，日志是手工构造的
        DeductStockCommand stuckStock = new DeductStockCommand();
        stuckStock.execute(); // 库存 9，命令状态 executed=true
        CreateReceivableCommand alreadyCompensated = new CreateReceivableCommand();
        alreadyCompensated.execute(); // 内存里未补偿，但日志标记已补偿，resume 必须跳过

        Path log = Paths.get("out/saga-MANUAL1.log");
        Files.createDirectories(log.toAbsolutePath().getParent());
        List<String> manual = Arrays.asList(
                "1|STEP_DEDUCT_STOCK|PENDING|2026-12-21T10:00:00.000",
                "1|STEP_DEDUCT_STOCK|DONE|2026-12-21T10:00:01.000",
                "2|STEP_CREATE_AR|PENDING|2026-12-21T10:00:02.000",
                "2|STEP_CREATE_AR|DONE|2026-12-21T10:00:03.000",
                "2|STEP_CREATE_AR|COMPENSATED|2026-12-21T10:00:04.000",
                "3|STEP_RESERVE_CREDIT|PENDING|2026-12-21T10:00:05.000");
        Files.write(log, manual, StandardCharsets.UTF_8);

        SagaExecutor resumeExecutor = new SagaExecutor()
                .add(stuckStock).add(alreadyCompensated);
        boolean resumed = resumeExecutor.resume("MANUAL1");
        check(resumed, "resume 应成功处理 DONE 未补偿步骤");
        check(stuckStock.getStock() == 10, "resume 应补偿 seq1 的 DONE 步骤，库存回到 10");
        check(alreadyCompensated.getCompensateCount() == 0,
                "日志已 COMPENSATED 的 seq2 必须跳过，不能再次补偿");

        List<String> afterFirst = resumeExecutor.readLog("MANUAL1");
        check(afterFirst.size() == manual.size() + 1,
                "resume 只应为 seq1 追加一条 COMPENSATED 日志，实际新增="
                        + (afterFirst.size() - manual.size()));
        check(indexOfPrefix(afterFirst, "1|STEP_DEDUCT_STOCK|COMPENSATED|") >= 0,
                "日志应追加 seq1 COMPENSATED");

        // 第二次 resume：seq1 已 COMPENSATED，跳过，不新增日志、不重复改状态
        boolean resumedAgain = resumeExecutor.resume("MANUAL1");
        check(resumedAgain, "第二次 resume 应成功且无事可做");
        check(resumeExecutor.readLog("MANUAL1").size() == afterFirst.size(),
                "第二次 resume 不应新增日志");
        check(stuckStock.getStock() == 10, "第二次 resume 不应重复补偿库存");
        System.out.println("[PASS] 断点续跑只补偿 DONE 未补偿步骤，已 COMPENSATED 跳过且幂等");
    }

    private static void testSuccessAndMissingLog() {
        DeductStockCommand stock = new DeductStockCommand();
        ReserveCreditCommand credit = new ReserveCreditCommand(false);
        CreateReceivableCommand receivable = new CreateReceivableCommand();
        SagaExecutor executor = new SagaExecutor()
                .add(stock).add(credit).add(receivable);
        boolean ok = executor.run("S000");
        check(ok, "全部步骤成功时 run 应返回 true");
        check(stock.getStock() == 9, "成功 Saga 不使用补偿");
        check(credit.getCredit().compareTo(new java.math.BigDecimal("9000.00")) == 0,
                "成功 Saga 应占用 1000 额度");
        check(executor.readLog("S000").size() == 6,
                "3 个步骤应各写 PENDING 与 DONE 两行日志");
        check(!executor.resume("NO_SUCH_SAGA"), "不存在的 Saga 日志 resume 应返回 false");
        check(!executor.run(" "), "空 sagaId 的 run 应返回 false");
        System.out.println("[PASS] 成功 Saga 日志与无效 sagaId 分支");
    }

    private static int indexOfPrefix(List<String> lines, String prefix) {
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).startsWith(prefix)) {
                return i;
            }
        }
        return -1;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
