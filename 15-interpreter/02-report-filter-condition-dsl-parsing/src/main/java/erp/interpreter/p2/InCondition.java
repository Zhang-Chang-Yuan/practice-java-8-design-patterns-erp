package erp.interpreter.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/** in 条件。 */
public class InCondition implements Condition {
    private final String field;
    private final List<String> values = new ArrayList<String>();

    public InCondition(String field) {
        if (field == null || field.trim().isEmpty()) {
            throw new IllegalArgumentException("field 不能为空");
        }
        this.field = field.trim();
    }

    public InCondition add(String v) {
        if (v == null || v.trim().isEmpty()) {
            throw new IllegalArgumentException("in 列表值不能为空");
        }
        values.add(v.trim());
        return this;
    }

    public boolean test(Map<String, Object> row) {
        if (row == null || !row.containsKey(field) || row.get(field) == null) {
            return false;
        }
        String raw = String.valueOf(row.get(field));
        return values.contains(raw);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(field).append(" in (");
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(values.get(i));
        }
        return sb.append(')').toString();
    }

    public List<String> getValues() {
        return Collections.unmodifiableList(values);
    }
}
