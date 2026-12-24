package erp.interpreter.p3;

import java.math.BigDecimal;

/** 表达式节点：不支持的类型求值调用抛 UnsupportedOperationException。 */
public interface Node {
    BigDecimal number(Context ctx);

    default boolean bool(Context ctx) {
        throw new UnsupportedOperationException("节点不支持布尔求值: " + this);
    }

    String toString();
}
