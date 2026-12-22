package erp.interpreter.p3;

import java.util.*;
import java.math.BigDecimal;

/**
 * 求值上下文
 */
public class Context {
    private final Map<String, BigDecimal> vars = new HashMap<String, BigDecimal>();

    public void put(String name, BigDecimal value) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal get(String name) {
        // TODO: 未定义抛 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
