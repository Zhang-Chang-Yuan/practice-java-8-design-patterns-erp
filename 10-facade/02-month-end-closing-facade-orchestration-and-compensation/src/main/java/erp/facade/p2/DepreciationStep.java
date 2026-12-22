package erp.facade.p2;

/**
 * 计提折旧（子系统）
 */
public class DepreciationStep implements CloseStep {
    public String name() {
        // TODO: 计提折旧
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void execute(String period) {
        // TODO: 打印执行日志
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void compensate(String period) {
        // TODO: 打印冲销日志
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
