package erp.bridge.p3;

/** 纸张类型常量，私有构造防止实例化。 */
public final class PaperType {
    public static final String A4_MULTI = "A4_MULTI";
    public static final String A4 = "A4";
    public static final String LABEL_100x150 = "LABEL_100x150";

    private PaperType() {
        throw new UnsupportedOperationException("PaperType 是常量类，禁止实例化");
    }

    public static boolean isValid(String type) {
        return A4_MULTI.equals(type) || A4.equals(type) || LABEL_100x150.equals(type);
    }
}
