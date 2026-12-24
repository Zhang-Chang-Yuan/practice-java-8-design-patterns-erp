package erp.interpreter.p1;

import java.math.BigDecimal;

/** 规则：表达式 + 优惠金额。 */
public class Rule {
    private final String name;
    private final Expression expression;
    private final BigDecimal discount;

    public Rule(String name, Expression expression, BigDecimal discount) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        if (expression == null) {
            throw new IllegalArgumentException("expression 不能为空");
        }
        if (discount == null || discount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("discount 不能为空且不能为负数");
        }
        this.name = name.trim();
        this.expression = expression;
        this.discount = discount;
    }

    public String getName() { return name; }
    public Expression getExpression() { return expression; }
    public BigDecimal getDiscount() { return discount; }

    @Override
    public String toString() {
        return name + ": " + expression + " => 减 " + discount.toPlainString();
    }
}
