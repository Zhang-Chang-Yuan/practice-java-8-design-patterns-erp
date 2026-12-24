package erp.command.p1;

/** 库存调整命令。 */
public interface Command {
    void execute();

    void undo();

    String description();
}
