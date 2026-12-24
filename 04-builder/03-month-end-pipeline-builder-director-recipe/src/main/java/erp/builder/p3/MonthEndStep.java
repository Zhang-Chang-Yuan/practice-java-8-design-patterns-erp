package erp.builder.p3;

/** 月结步骤。 */
public interface MonthEndStep {
    String name();

    void execute(MonthEndContext ctx);
}
