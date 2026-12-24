package erp.interpreter.p1;

/** 或表达式。 */
public class OrExpression implements Expression {
    private final Expression left;
    private final Expression right;

    public OrExpression(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("OrExpression 左右表达式不能为空");
        }
        this.left = left;
        this.right = right;
    }

    public boolean interpret(Condition ctx) {
        return left.interpret(ctx) || right.interpret(ctx);
    }

    public String toString() {
        return "(" + left + " OR " + right + ")";
    }
}
