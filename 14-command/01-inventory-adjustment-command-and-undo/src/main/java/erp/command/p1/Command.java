package erp.command.p1;

/**
 * 命令
 */
public interface Command {
    /** TODO: 执行 */
    void execute();

    /** TODO: 撤销 */
    void undo();

    /** TODO: 描述（写日志用） */
    String description();
}
