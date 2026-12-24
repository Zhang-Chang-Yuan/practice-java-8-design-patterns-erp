package erp.interpreter.p1;

import java.math.BigDecimal;

/** 促销规则上下文。 */
public class Condition {
    private final BigDecimal amount;
    private final String category;
    private final boolean newCustomer;

    public Condition(BigDecimal amount, String category, boolean newCustomer) {
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        this.amount = amount;
        this.category = category == null ? "" : category.trim();
        this.newCustomer = newCustomer;
    }

    public BigDecimal getAmount() { return amount; }
    public String getCategory() { return category; }
    public boolean isNewCustomer() { return newCustomer; }

    @Override
    public String toString() {
        return "Condition{amount=" + amount.toPlainString() + ", category='" + category
                + "', newCustomer=" + newCustomer + "}";
    }
}
