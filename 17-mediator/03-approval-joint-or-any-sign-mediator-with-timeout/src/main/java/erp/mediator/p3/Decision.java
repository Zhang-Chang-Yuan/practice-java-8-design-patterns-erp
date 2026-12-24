package erp.mediator.p3;

/** 决策状态常量。 */
public final class Decision {
    public static final int PENDING = 0;
    public static final int APPROVED = 1;
    public static final int REJECTED = 2;
    public static final int TIMEOUT = 3;

    private Decision() {
        // 工具常量类禁止实例化
    }

    public static String nameOf(int d) {
        switch (d) {
            case PENDING: return "PENDING";
            case APPROVED: return "APPROVED";
            case REJECTED: return "REJECTED";
            case TIMEOUT: return "TIMEOUT";
            default: throw new IllegalArgumentException("未知决策状态: " + d);
        }
    }
}
