package erp.command.p2;

/** 过账命令接口。 */
public interface Command {
    void execute();

    void undo();

    String description();
}
