package erp.interpreter.p3;

import java.math.BigDecimal;

/**
 * 四则运算
 */
public class ArithNode implements Node {
    private final char op;
    private final Node left;
    private final Node right;

    public ArithNode(char op, Node left, Node right) {
        // TODO: 只接受 + - * /
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal number(Context ctx) {
        // TODO: 除零抛 ArithmeticException 并带上表达式
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: (左 op 右)
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
