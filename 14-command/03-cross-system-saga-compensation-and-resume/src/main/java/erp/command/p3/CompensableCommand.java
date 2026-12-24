package erp.command.p3;

/** 可补偿命令：Saga 的正向动作与业务冲销。 */
public interface CompensableCommand {
    String id();

    void execute();

    /** 补偿是业务冲销，必须幂等：重复调用不能重复冲销。 */
    void compensate();
}
