package erp.interpreter.p1;

import java.math.BigDecimal;

/** 金额大于（严格 >）。 */
public class AmountGreaterThan implements Expression {
    private final BigDecimal threshold;

    public AmountGreaterThan(BigDecimal threshold) {
        if (threshold == null) {
            throw new IllegalArgumentException("threshold 不能为空");
        }
        this.threshold = threshold;
    }

    public boolean interpret(Condition ctx) {
        return ctx != null && ctx.getAmount().compareTo(threshold) > 0;
    }

    public String toString() {
        return "(金额 > " + threshold.toPlainString() + ")";
    }
}
