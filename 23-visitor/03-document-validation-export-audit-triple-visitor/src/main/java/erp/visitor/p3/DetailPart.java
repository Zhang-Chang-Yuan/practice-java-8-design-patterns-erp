package erp.visitor.p3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 明细。 */
public class DetailPart implements DocumentPart {
    private final List<BigDecimal> amounts = new ArrayList<BigDecimal>();

    public void accept(DocumentVisitor v) {
        v.visit(this);
    }

    public String title() {
        return "明细";
    }

    public DetailPart addAmount(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        amounts.add(amount);
        return this;
    }

    public List<BigDecimal> getAmounts() {
        return Collections.unmodifiableList(new ArrayList<BigDecimal>(amounts));
    }

    public BigDecimal sum() {
        BigDecimal sum = BigDecimal.ZERO;
        for (BigDecimal amount : amounts) {
            sum = sum.add(amount);
        }
        return sum;
    }
}
