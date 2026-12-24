package erp.interpreter.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 四则运算节点，按 BigDecimal 计算。 */
public class ArithNode implements Node {
    private final char op;
    private final Node left;
    private final Node right;

    public ArithNode(char op, Node left, Node right) {
        if (op != '+' && op != '-' && op != '*' && op != '/') {
            throw new IllegalArgumentException("不支持的算术运算符: " + op);
        }
        if (left == null || right == null) {
            throw new IllegalArgumentException("ArithNode 左右操作数不能为空");
        }
        this.op = op;
        this.left = left;
        this.right = right;
    }

    public BigDecimal number(Context ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("Context 不能为空");
        }
        BigDecimal l = left.number(ctx);
        BigDecimal r = right.number(ctx);
        switch (op) {
            case '+': return l.add(r);
            case '-': return l.subtract(r);
            case '*': return l.multiply(r);
            case '/':
                if (r.compareTo(BigDecimal.ZERO) == 0) {
                    String expr = ctx.getExpression();
                    throw new ArithmeticException("除零错误，表达式: "
                            + (expr == null || expr.trim().isEmpty() ? this.toString() : expr));
                }
                return l.divide(r, 10, RoundingMode.HALF_UP);
            default:
                throw new IllegalStateException("未知算术运算符: " + op);
        }
    }

    public String toString() {
        return "(" + left + " " + op + " " + right + ")";
    }
}
