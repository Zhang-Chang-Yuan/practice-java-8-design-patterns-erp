package erp.command.p3;

/**
 * 生成应收（子系统 C）
 */
public class CreateReceivableCommand implements CompensableCommand {
    public String id() {
        // TODO: 返回 STEP_CREATE_AR
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void execute() {
        // TODO: 打印生成应收单
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void compensate() {
        // TODO: 打印冲销应收单（幂等）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
