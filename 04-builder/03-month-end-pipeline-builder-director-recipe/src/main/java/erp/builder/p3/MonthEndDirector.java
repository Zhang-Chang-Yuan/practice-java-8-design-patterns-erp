package erp.builder.p3;

/**
 * 月结配方（Director）：只负责步骤组合与顺序，不负责执行。
 */
public class MonthEndDirector {
    public MonthEndJob standardJob() {
        return new MonthEndJobBuilder()
                .step(step("计提折旧"))
                .step(step("结转成本"))
                .step(step("生成凭证"))
                .step(step("银行对账"))
                .step(step("出报表"))
                .step(step("锁账"))
                .build("标准月结");
    }

    /**
     * 小公司配方按需求只跑“结转成本 + 出报表”。本配方不包含锁账；
     * 若某小公司也需要锁账，应把锁账步骤加在最后。
     */
    public MonthEndJob liteJob() {
        return new MonthEndJobBuilder()
                .step(step("结转成本"))
                .step(step("出报表"))
                .build("小公司月结");
    }

    /** 集团配方：标准六步 + 外币重估，插在生成凭证之前。 */
    public MonthEndJob withRevaluation() {
        return new MonthEndJobBuilder()
                .step(step("计提折旧"))
                .step(step("结转成本"))
                .step(step("外币重估"))
                .step(step("生成凭证"))
                .step(step("银行对账"))
                .step(step("出报表"))
                .step(step("锁账"))
                .build("集团月结-含外币重估");
    }

    /** 演示用简单步骤：执行时记录执行日志，便于验证 dryRun 未真正执行。 */
    static MonthEndStep step(final String stepName) {
        return new MonthEndStep() {
            public String name() {
                return stepName;
            }

            public void execute(MonthEndContext ctx) {
                ctx.log("[EXECUTE] " + stepName + "，账期=" + ctx.getPeriod()
                        + "，公司=" + ctx.getCompanyCode());
            }
        };
    }
}
