package erp.facade.p2;

/** 月结步骤（子系统统一抽象）。 */
public interface CloseStep {
    String name();

    void execute(String period);

    void compensate(String period);
}
