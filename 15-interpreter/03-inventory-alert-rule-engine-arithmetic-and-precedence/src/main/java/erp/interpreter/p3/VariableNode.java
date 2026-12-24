package erp.interpreter.p3;

import java.math.BigDecimal;

/** 变量节点。 */
public class VariableNode implements Node {
    private final String name;

    public VariableNode(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("变量名不能为空");
        }
        this.name = name.trim();
    }

    public BigDecimal number(Context ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("Context 不能为空");
        }
        return ctx.get(name);
    }

    public String toString() {
        return name;
    }
}
