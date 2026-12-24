package erp.flyweight.p3;

import java.util.Locale;

/** 字段权限享元（不可变内在状态）。 */
public final class FieldPermission {
    public static final String VISIBLE = "VISIBLE";
    public static final String MASK = "MASK";
    public static final String HIDE = "HIDE";
    private final String fieldName;
    private final String maskType;
    private final String maskRule;

    public FieldPermission(String fieldName, String maskType, String maskRule) {
        if (fieldName == null || fieldName.trim().isEmpty()) {
            throw new IllegalArgumentException("fieldName 不能为空");
        }
        if (maskType == null) {
            throw new IllegalArgumentException("maskType 不能为空");
        }
        String normalizedType = maskType.trim().toUpperCase(Locale.ROOT);
        if (!VISIBLE.equals(normalizedType) && !MASK.equals(normalizedType)
                && !HIDE.equals(normalizedType)) {
            throw new IllegalArgumentException("非法 maskType: " + maskType);
        }
        this.fieldName = fieldName.trim();
        this.maskType = normalizedType;
        this.maskRule = maskRule == null ? "" : maskRule.trim();
    }

    public String getFieldName() { return fieldName; }
    public String getMaskType() { return maskType; }
    public String getMaskRule() { return maskRule; }

    @Override
    public String toString() {
        return "FieldPermission{fieldName='" + fieldName + "', maskType='" + maskType
                + "', maskRule='" + maskRule + "'}";
    }
}
