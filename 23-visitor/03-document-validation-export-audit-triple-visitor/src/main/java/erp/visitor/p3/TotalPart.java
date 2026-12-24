package erp.visitor.p3;

import java.math.BigDecimal;

/** 合计。 */
public class TotalPart implements DocumentPart {
    private final BigDecimal total;

    public TotalPart(BigDecimal total) {
        if (total == null) {
            throw new IllegalArgumentException("total 不能为空");
        }
        this.total = total;
    }

    public void accept(DocumentVisitor v) {
        v.visit(this);
    }

    public String title() {
        return "合计";
    }

    public BigDecimal getTotal() {
        return total;
    }
}
