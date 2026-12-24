package erp.interpreter.p3;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** 求值上下文：变量表 + 当前表达式（用于错误消息）。 */
public class Context {
    private final Map<String, BigDecimal> vars = new LinkedHashMap<String, BigDecimal>();
    private String expression = "";

    public void put(String name, BigDecimal value) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("变量名不能为空");
        }
        if (value == null) {
            throw new IllegalArgumentException("变量值不能为空: " + name);
        }
        vars.put(name.trim(), value);
    }

    public BigDecimal get(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("变量名不能为空");
        }
        BigDecimal value = vars.get(name.trim());
        if (value == null) {
            throw new IllegalArgumentException("未知变量: " + name);
        }
        return value;
    }

    public void setExpression(String expression) {
        this.expression = expression == null ? "" : expression;
    }

    public String getExpression() {
        return expression;
    }

    @Override
    public String toString() {
        return "Context{vars=" + vars + "}";
    }
}
