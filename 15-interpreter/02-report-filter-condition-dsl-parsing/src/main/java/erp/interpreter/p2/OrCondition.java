package erp.interpreter.p2;

import java.util.Map;

/** 或条件。 */
public class OrCondition implements Condition {
    private final Condition left;
    private final Condition right;

    public OrCondition(Condition left, Condition right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("OrCondition 左右条件不能为空");
        }
        this.left = left;
        this.right = right;
    }

    public boolean test(Map<String, Object> row) {
        return left.test(row) || right.test(row);
    }

    public String toString() {
        return "(" + left + " OR " + right + ")";
    }
}
