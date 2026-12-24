package erp.interpreter.p2;

import java.util.Map;

/** 与条件。 */
public class AndCondition implements Condition {
    private final Condition left;
    private final Condition right;

    public AndCondition(Condition left, Condition right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("AndCondition 左右条件不能为空");
        }
        this.left = left;
        this.right = right;
    }

    public boolean test(Map<String, Object> row) {
        return left.test(row) && right.test(row);
    }

    public String toString() {
        return "(" + left + " AND " + right + ")";
    }
}
