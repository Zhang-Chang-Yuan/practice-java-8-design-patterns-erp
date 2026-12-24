package erp.interpreter.p2;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** 比较条件：支持数值/字符串/ISO 日期；数值优先按 BigDecimal 比较。 */
public class CompareCondition implements Condition {
    private static final Set<String> OPS = new HashSet<String>(
            Arrays.asList("=", "!=", ">", ">=", "<", "<="));

    private final String field;
    private final String op;
    private final String value;

    public CompareCondition(String field, String op, String value) {
        if (field == null || field.trim().isEmpty()) {
            throw new IllegalArgumentException("field 不能为空");
        }
        if (op == null) {
            throw new IllegalArgumentException("op 不能为空");
        }
        String normalized = "==".equals(op.trim()) ? "=" : op.trim();
        if (!OPS.contains(normalized)) {
            throw new IllegalArgumentException("不支持的比较运算符: " + op);
        }
        if (value == null) {
            throw new IllegalArgumentException("value 不能为空");
        }
        this.field = field.trim();
        this.op = normalized;
        this.value = value;
    }

    public boolean test(Map<String, Object> row) {
        if (row == null) {
            return false;
        }
        Object raw = row.get(field);
        if (raw == null) {
            return "!=".equals(op);
        }
        BigDecimal leftNumber = toDecimal(raw);
        BigDecimal rightNumber = toDecimal(value);
        int cmp;
        if (leftNumber != null && rightNumber != null) {
            cmp = leftNumber.compareTo(rightNumber);
        } else {
            cmp = String.valueOf(raw).compareTo(value);
        }
        if ("=".equals(op)) {
            return cmp == 0;
        }
        if ("!=".equals(op)) {
            return cmp != 0;
        }
        if (">".equals(op)) {
            return cmp > 0;
        }
        if (">=".equals(op)) {
            return cmp >= 0;
        }
        if ("<".equals(op)) {
            return cmp < 0;
        }
        return cmp <= 0;
    }

    public String toString() {
        return field + " " + op + " " + value;
    }

    private static BigDecimal toDecimal(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        }
        try {
            return new BigDecimal(String.valueOf(value).trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
