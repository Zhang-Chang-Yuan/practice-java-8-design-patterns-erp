package erp.bridge.p3;

/**
 * 纸张类型常量
 */
public final class PaperType {
    public static final String A4_MULTI = "A4_MULTI";
    public static final String A4 = "A4";
    public static final String LABEL_100x150 = "LABEL_100x150";

    private PaperType() {
        // TODO: 工具类，禁止实例化
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public static boolean isValid(String type) {
        // TODO: 校验是否属于已知类型
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
