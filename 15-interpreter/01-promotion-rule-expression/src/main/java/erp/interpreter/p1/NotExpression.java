package erp.interpreter.p1;

/** 非表达式（加分项，新增表达式类型无需改已有表达式）。 */
public class NotExpression implements Expression {
    private final Expression inner;

    public NotExpression(Expression inner) {
        if (inner == null) {
            throw new IllegalArgumentException("inner 不能为空");
        }
        this.inner = inner;
    }

    public boolean interpret(Condition ctx) {
        return !inner.interpret(ctx);
    }

    public String toString() {
        return "(NOT " + inner + ")";
    }
}
