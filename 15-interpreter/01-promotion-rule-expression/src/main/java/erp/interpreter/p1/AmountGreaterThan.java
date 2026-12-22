package erp.interpreter.p1;

import java.math.BigDecimal;

/**
 * 金额大于
 */
public class AmountGreaterThan implements Expression {
    private final BigDecimal threshold;

    public AmountGreaterThan(BigDecimal threshold) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean interpret(Condition ctx) {
        // TODO: 用 compareTo
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 金额 > 1000
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
