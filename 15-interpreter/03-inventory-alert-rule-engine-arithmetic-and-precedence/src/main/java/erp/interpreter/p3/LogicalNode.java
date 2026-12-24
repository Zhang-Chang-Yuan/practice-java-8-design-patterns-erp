package erp.interpreter.p3;

import java.math.BigDecimal;
import java.util.Locale;

/** 逻辑运算：and / or / not，支持短路。 */
public class LogicalNode implements Node {
    private final String op;
    private final Node left;
    private final Node right;

    public LogicalNode(String op, Node left, Node right) {
        if (op == null) {
            throw new IllegalArgumentException("逻辑运算符不能为空");
        }
        String normalized = op.trim().toLowerCase(Locale.ROOT);
        if (!"and".equals(normalized) && !"or".equals(normalized) && !"not".equals(normalized)) {
            throw new IllegalArgumentException("不支持的逻辑运算符: " + op);
        }
        if (left == null) {
            throw new IllegalArgumentException("左操作数不能为空");
        }
        if (!"not".equals(normalized) && right == null) {
            throw new IllegalArgumentException(normalized + " 的右操作数不能为空");
        }
        this.op = normalized;
        this.left = left;
        this.right = right;
    }

    public BigDecimal number(Context ctx) {
        throw new UnsupportedOperationException("逻辑节点不支持数值求值: " + this);
    }

    public boolean bool(Context ctx) {
        if ("not".equals(op)) {
            return !left.bool(ctx);
        }
        if ("and".equals(op)) {
            return left.bool(ctx) && right.bool(ctx);
        }
        return left.bool(ctx) || right.bool(ctx);
    }

    public String toString() {
        if ("not".equals(op)) {
            return "(NOT " + left + ")";
        }
        return "(" + left + " " + op.toUpperCase(Locale.ROOT) + " " + right + ")";
    }
}
