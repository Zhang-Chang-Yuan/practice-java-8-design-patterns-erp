package erp.interpreter.p1;

/** 与表达式。 */
public class AndExpression implements Expression {
    private final Expression left;
    private final Expression right;

    public AndExpression(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("AndExpression 左右表达式不能为空");
        }
        this.left = left;
        this.right = right;
    }

    public boolean interpret(Condition ctx) {
        return left.interpret(ctx) && right.interpret(ctx);
    }

    public String toString() {
        return "(" + left + " AND " + right + ")";
    }
}
