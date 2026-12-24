package erp.interpreter.p3;

import java.math.BigDecimal;

/** 数字字面量。 */
public class NumberNode implements Node {
    private final BigDecimal value;

    public NumberNode(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("value 不能为空");
        }
        this.value = value;
    }

    public BigDecimal number(Context ctx) {
        return value;
    }

    public String toString() {
        if (value.compareTo(BigDecimal.ZERO) == 0) {
            return "0";
        }
        return value.stripTrailingZeros().toPlainString();
    }
}
