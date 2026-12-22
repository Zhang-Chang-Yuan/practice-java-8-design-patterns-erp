package erp.builder.p3;

/**
 * 月结步骤
 */
public interface MonthEndStep {
    /** TODO: 步骤名 */
    String name();

    /** TODO: 执行 */
    void execute(MonthEndContext ctx);
}
