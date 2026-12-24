package erp.builder.p3;

import java.time.YearMonth;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/** 月结流水线构建器与 Director 配方验收演示。 */
public class Demo {
    public static void main(String[] args) {
        MonthEndDirector director = new MonthEndDirector();

        MonthEndJob standard = director.standardJob();
        MonthEndJob lite = director.liteJob();
        MonthEndJob revaluation = director.withRevaluation();

        System.out.println("标准配方步骤: " + standard.stepNames());
        System.out.println("小公司配方步骤: " + lite.stepNames());
        System.out.println("集团配方步骤: " + revaluation.stepNames());

        check(standard.stepNames().equals(Arrays.asList(
                "计提折旧", "结转成本", "生成凭证", "银行对账", "出报表", "锁账")),
                "标准配方步骤顺序不正确");
        check(lite.stepNames().equals(Arrays.asList("结转成本", "出报表")),
                "小公司配方应只有两步");
        check(revaluation.stepNames().indexOf("外币重估")
                        == revaluation.stepNames().indexOf("生成凭证") - 1,
                "外币重估应插在生成凭证之前");
        check("锁账".equals(revaluation.stepNames().get(revaluation.stepNames().size() - 1)),
                "锁账必须在最后");

        runAndPrint(standard, YearMonth.of(2026, 12), "CN001");
        runAndPrint(lite, YearMonth.of(2026, 12), "SMALL01");
        runAndPrint(revaluation, YearMonth.of(2026, 12), "GROUP01");

        testSkip();
        testStepsIf();
        testDryRun(standard);
        testValidation();
        System.out.println("[PASS] 04-3 月结流水线构建器全部验收项通过");
    }

    private static void runAndPrint(MonthEndJob job, YearMonth period, String company) {
        MonthEndContext ctx = new MonthEndContext(period, company, false);
        long start = System.nanoTime();
        job.run(ctx);
        long totalMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
        System.out.println("--- 运行 " + job.getName() + "，总耗时=" + totalMs + " ms ---");
        boolean sawExecute = false;
        for (String line : ctx.getLogs()) {
            System.out.println("  " + line);
            if (line.contains("[EXECUTE]")) {
                sawExecute = true;
            }
        }
        check(sawExecute, "非 dryRun 作业应真正执行步骤");
    }

    private static void testSkip() {
        MonthEndJob job = new MonthEndJobBuilder()
                .step(MonthEndDirector.step("结转成本"))
                .step(MonthEndDirector.step("银行对账"))
                .step(MonthEndDirector.step("出报表"))
                .step(MonthEndDirector.step("锁账"))
                .skip("银行对账")
                .build("跳过银行对账");
        check(job.stepNames().equals(Arrays.asList("结转成本", "出报表", "锁账")),
                "skip 后应不包含银行对账");
        MonthEndContext ctx = new MonthEndContext(YearMonth.of(2026, 12), "SKIP01", false);
        job.run(ctx);
        for (String line : ctx.getLogs()) {
            check(!line.contains("[EXECUTE] 银行对账"), "被 skip 的步骤不应执行");
        }
        System.out.println("[PASS] skip 移除步骤: " + job.stepNames());
    }

    private static void testStepsIf() {
        MonthEndJob job = new MonthEndJobBuilder()
                .step(MonthEndDirector.step("结转成本"))
                .stepsIf(false, MonthEndDirector.step("条件不满足步骤"))
                .stepsIf(true, MonthEndDirector.step("条件满足步骤"))
                .step(MonthEndDirector.step("锁账"))
                .build("条件步骤");
        List<String> names = job.stepNames();
        check(names.contains("条件满足步骤"), "stepsIf(true) 步骤应出现");
        check(!names.contains("条件不满足步骤"), "stepsIf(false) 步骤不应出现");
        System.out.println("[PASS] stepsIf 条件步骤: " + names);
    }

    private static void testDryRun(MonthEndJob job) {
        MonthEndContext ctx = new MonthEndContext(YearMonth.of(2026, 12), "DRY01", true);
        job.run(ctx);
        int dryLines = 0;
        for (String line : ctx.getLogs()) {
            check(!line.contains("[EXECUTE]"), "dryRun 不应真正执行步骤: " + line);
            if (line.contains("[DRY-RUN]")) {
                dryLines++;
            }
        }
        check(dryLines == job.stepNames().size(), "dryRun 应为每个步骤记录跳过日志");
        System.out.println("[PASS] dryRun=true 未执行任何步骤，跳过日志=" + dryLines);
    }

    private static void testValidation() {
        try {
            new MonthEndJobBuilder().step(null);
            throw new AssertionError("null 步骤应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new MonthEndJobBuilder().stepsIf(true, (MonthEndStep) null);
            throw new AssertionError("stepsIf 中的 null 步骤应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new MonthEndJobBuilder().build("空作业");
            throw new AssertionError("空作业应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            // 预期
        }
        try {
            new MonthEndJobBuilder()
                    .step(MonthEndDirector.step("锁账"))
                    .step(MonthEndDirector.step("出报表"))
                    .build("错误顺序");
            throw new AssertionError("锁账不在最后应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("锁账"), "顺序异常信息应包含锁账");
        }

        MonthEndContext ctx = new MonthEndContext(YearMonth.of(2026, 12), "C1", false);
        try {
            ctx.getLogs().add("HACK");
            throw new AssertionError("getLogs 应为只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        System.out.println("[PASS] null 步骤、空作业、锁账顺序校验");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
