package erp.mediator.p3;

/**
 * 决策状态常量
 */
public final class Decision {
    public static final int PENDING = 0;
    public static final int APPROVED = 1;
    public static final int REJECTED = 2;
    public static final int TIMEOUT = 3;

    private Decision() {
        // TODO: 禁止实例化
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public static String nameOf(int d) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
