package erp.composite.p3;

/**
 * 勾选状态常量
 */
public final class CheckState {
    public static final int UNCHECKED = 0;
    public static final int CHECKED = 1;
    public static final int PARTIAL = 2;

    private CheckState() {
        // TODO: 禁止实例化
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public static String nameOf(int state) {
        // TODO: 返回文本，非法值抛 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
