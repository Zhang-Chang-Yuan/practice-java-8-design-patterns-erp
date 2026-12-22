package erp.flyweight.p3;

/**
 * 字段权限享元（不可变）
 */
public final class FieldPermission {
    public static final String VISIBLE = "VISIBLE";
    public static final String MASK = "MASK";
    public static final String HIDE = "HIDE";
    private final String fieldName;
    private final String maskType;
    private final String maskRule;

    public FieldPermission(String fieldName, String maskType, String maskRule) {
        // TODO: 校验 maskType 合法性
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getFieldName() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getMaskType() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getMaskRule() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
