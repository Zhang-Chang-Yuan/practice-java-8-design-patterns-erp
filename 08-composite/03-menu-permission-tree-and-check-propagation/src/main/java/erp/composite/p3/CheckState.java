package erp.composite.p3;

/** 勾选状态常量。 */
public final class CheckState {
    public static final int UNCHECKED = 0;
    public static final int CHECKED = 1;
    public static final int PARTIAL = 2;

    private CheckState() {
        throw new UnsupportedOperationException("CheckState 是常量类，禁止实例化");
    }

    public static String nameOf(int state) {
        switch (state) {
            case UNCHECKED:
                return "UNCHECKED";
            case CHECKED:
                return "CHECKED";
            case PARTIAL:
                return "PARTIAL";
            default:
                throw new IllegalArgumentException("未知勾选状态: " + state);
        }
    }
}
