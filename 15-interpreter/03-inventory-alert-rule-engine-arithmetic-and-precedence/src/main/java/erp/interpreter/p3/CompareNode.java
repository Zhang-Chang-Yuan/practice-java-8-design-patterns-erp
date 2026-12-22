package erp.interpreter.p3;

import java.math.BigDecimal;

/**
 * 比较运算（返回布尔）
 */
public class CompareNode implements Node {
    private final String op;
    private final Node left;
    private final Node right;

    public CompareNode(String op, Node left, Node right) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal number(Context ctx) {
        // TODO: 不支持，抛 UnsupportedOperationException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean bool(Context ctx) {
        // TODO: 用 compareTo
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
