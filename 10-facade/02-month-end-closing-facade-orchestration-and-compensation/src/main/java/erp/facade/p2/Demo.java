package erp.facade.p2;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/** 月结门面编排与反向补偿验收演示。 */
public class Demo {
    public static void main(String[] args) {
        testFailureAndReverseCompensation();
        testCompensationFailureBestEffort();
        testDryRun();
        testInvalidPeriod();
        System.out.println("[PASS] 10-2 月结门面编排与补偿全部验收项通过");
    }

    private static void testFailureAndReverseCompensation() {
        MonthEndFacade facade = new MonthEndFacade();
        facade.addStep(new DepreciationStep());
        facade.addStep(new CostCarryStep());
        facade.addStep(new LedgerStep());
        facade.addStep(new BankReconcileStep(true));

        CloseResult result = facade.run("2026-12");
        check(!result.isSuccess(), "第 4 步失败时结果应为失败");
        check("银行对账".equals(result.getFailedStep()), "失败步骤应为银行对账");
        check(result.getSucceeded().equals(Arrays.asList("计提折旧", "结转成本", "生成凭证")),
                "成功步骤顺序不正确: " + result.getSucceeded());
        check(result.getCompensated().equals(Arrays.asList("生成凭证", "结转成本", "计提折旧")),
                "补偿必须严格倒序 3->2->1，实际: " + result.getCompensated());
        System.out.println("[RESULT] " + result);
    }

    private static void testCompensationFailureBestEffort() {
        CloseStep badCompensation = new CloseStep() {
            public String name() {
                return "生成凭证";
            }

            public void execute(String period) {
                System.out.println("[EXECUTE] 生成凭证(补偿将失败) period=" + period);
            }

            public void compensate(String period) {
                throw new RuntimeException("凭证冲销接口不可用");
            }
        };
        MonthEndFacade facade = new MonthEndFacade();
        facade.addStep(new DepreciationStep());
        facade.addStep(new CostCarryStep());
        facade.addStep(badCompensation);
        facade.addStep(new BankReconcileStep(true));

        CloseResult result = facade.run("2026-12");
        check(!result.isSuccess(), "仍应返回失败结果");
        check(result.getCompensationFailures().size() == 1,
                "应记录 1 条补偿失败，实际=" + result.getCompensationFailures());
        check(result.getCompensationFailures().get(0).contains("生成凭证"),
                "补偿失败应包含步骤名");
        check(result.getCompensated().equals(Arrays.asList("结转成本", "计提折旧")),
                "补偿失败后应继续补偿更早步骤，实际=" + result.getCompensated());
        System.out.println("[PASS] 补偿失败 best-effort: " + result);
    }

    private static void testDryRun() {
        final AtomicInteger executes = new AtomicInteger();
        CloseStep counting = new CloseStep() {
            public String name() { return "计数步骤"; }
            public void execute(String period) { executes.incrementAndGet(); }
            public void compensate(String period) { executes.incrementAndGet(); }
        };
        MonthEndFacade facade = new MonthEndFacade();
        facade.addStep(counting);
        facade.addStep(new DepreciationStep());
        facade.setDryRun(true);
        CloseResult result = facade.run("2026-12");
        check(result.isSuccess(), "dryRun 校验通过应返回成功");
        check(executes.get() == 0, "dryRun 不应执行任何步骤");
        check(result.getMessage().contains("dryRun"), "dryRun 结果消息应明确说明");
        System.out.println("[PASS] dryRun 未调用 execute: " + result);
    }

    private static void testInvalidPeriod() {
        MonthEndFacade facade = new MonthEndFacade();
        facade.addStep(new DepreciationStep());
        CloseResult result = facade.run(" ");
        check(!result.isSuccess(), "空账期应返回失败结果而不是抛异常");
        check("参数校验".equals(result.getFailedStep()), "失败步骤应为参数校验");
        check(result.getSucceeded().isEmpty(), "参数失败不应执行任何步骤");
        System.out.println("[PASS] 空账期不抛异常，失败写入结果");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
