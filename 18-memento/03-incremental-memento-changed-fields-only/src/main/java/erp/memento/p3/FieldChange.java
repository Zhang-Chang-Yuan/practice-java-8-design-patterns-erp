package erp.memento.p3;

/** 单个字段变更：oldValue -> newValue。 */
public class FieldChange {
    private final String field;
    private final String oldValue;
    private final String newValue;

    public FieldChange(String field, String oldValue, String newValue) {
        if (field == null || field.trim().isEmpty()) {
            throw new IllegalArgumentException("field 不能为空");
        }
        this.field = field.trim();
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

    public String getField() { return field; }
    public String getOldValue() { return oldValue; }
    public String getNewValue() { return newValue; }

    @Override
    public String toString() {
        return field + ": " + display(oldValue) + " -> " + display(newValue);
    }

    private static String display(String value) {
        return value == null ? "<null>" : value;
    }
}
