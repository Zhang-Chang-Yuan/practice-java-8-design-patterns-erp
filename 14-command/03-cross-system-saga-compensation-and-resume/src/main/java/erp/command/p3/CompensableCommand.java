package erp.command.p3;

/**
 * 可补偿命令
 */
public interface CompensableCommand {
    /** TODO: 命令标识（写日志用） */
    String id();

    /** TODO: 正向执行 */
    void execute();

    /** TODO: 补偿（业务冲销，必须幂等） */
    void compensate();
}
