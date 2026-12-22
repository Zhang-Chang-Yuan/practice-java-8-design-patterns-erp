package erp.facade.p2;

/**
 * 月结步骤（子系统统一抽象）
 */
public interface CloseStep {
    /** TODO: 步骤名 */
    String name();

    /** TODO: 执行 */
    void execute(String period);

    /** TODO: 补偿（冲销） */
    void compensate(String period);
}
