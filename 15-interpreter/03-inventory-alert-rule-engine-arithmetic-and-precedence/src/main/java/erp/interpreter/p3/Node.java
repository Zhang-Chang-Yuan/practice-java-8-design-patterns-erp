package erp.interpreter.p3;

import java.math.BigDecimal;

/**
 * 表达式节点
 */
public interface Node {
    /** TODO: 作为数值求值，类型不符抛 UnsupportedOperationException */
    BigDecimal number(Context ctx);

    default boolean bool(Context ctx) {
        // TODO: 作为布尔求值，默认实现抛 UnsupportedOperationException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 可读形式 */
    String toString();
}
