package erp.interpreter.p1;

/**
 * 或
 */
public class OrExpression implements Expression {
    private final Expression left;
    private final Expression right;

    public OrExpression(Expression left, Expression right) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean interpret(Condition ctx) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: (左 OR 右)
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
