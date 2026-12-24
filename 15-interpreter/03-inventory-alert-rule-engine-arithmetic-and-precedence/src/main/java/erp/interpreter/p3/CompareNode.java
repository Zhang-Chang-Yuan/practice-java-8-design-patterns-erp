package erp.interpreter.p3;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** 比较运算，返回布尔值。 */
public class CompareNode implements Node {
    private static final Set<String> OPS = new HashSet<String>(
            Arrays.asList("=", "==", "!=", ">", ">=", "<", "<="));

    private final String op;
    private final Node left;
    private final Node right;

    public CompareNode(String op, Node left, Node right) {
        if (op == null || !OPS.contains(op.trim())) {
            throw new IllegalArgumentException("不支持的比较运算符: " + op);
        }
        if (left == null || right == null) {
            throw new IllegalArgumentException("CompareNode 左右操作数不能为空");
        }
        this.op = "==".equals(op.trim()) ? "=" : op.trim();
        this.left = left;
        this.right = right;
    }

    public BigDecimal number(Context ctx) {
        throw new UnsupportedOperationException("比较节点不支持数值求值: " + this);
    }

    public boolean bool(Context ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("Context 不能为空");
        }
        int cmp = left.number(ctx).compareTo(right.number(ctx));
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
        return "(" + left + " " + op + " " + right + ")";
    }
}
