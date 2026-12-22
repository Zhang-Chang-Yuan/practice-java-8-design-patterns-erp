package erp.interpreter.p3;

import java.math.BigDecimal;

/**
 * 逻辑运算（and/or/not）
 */
public class LogicalNode implements Node {
    private final String op;
    private final Node left;
    private final Node right;

    public LogicalNode(String op, Node left, Node right) {
        // TODO: not 时 right 可为 null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal number(Context ctx) {
        // TODO: 不支持
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean bool(Context ctx) {
        // TODO: not 取反，其余按短路求值
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
