package erp.visitor.p3;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** 审计统计访问者：统计四类元素数量与累计金额（明细金额 + 合计）。 */
public class AuditVisitor implements DocumentVisitor {
    private final Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
    private BigDecimal amount = BigDecimal.ZERO;

    public AuditVisitor() {
        counts.put("表头", Integer.valueOf(0));
        counts.put("明细", Integer.valueOf(0));
        counts.put("合计", Integer.valueOf(0));
        counts.put("附注", Integer.valueOf(0));
    }

    public void visit(HeaderPart p) {
        increment("表头");
    }

    public void visit(DetailPart p) {
        increment("明细");
        for (BigDecimal value : p.getAmounts()) {
            amount = amount.add(value);
        }
    }

    public void visit(TotalPart p) {
        increment("合计");
        amount = amount.add(p.getTotal());
    }

    public void visit(NotePart p) {
        increment("附注");
    }

    private void increment(String key) {
        Integer old = counts.get(key);
        counts.put(key, Integer.valueOf((old == null ? 0 : old.intValue()) + 1));
    }

    public int getCount(String type) {
        Integer count = counts.get(type);
        return count == null ? 0 : count.intValue();
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String summary() {
        return "Audit{表头=" + getCount("表头") + ", 明细=" + getCount("明细")
                + ", 合计=" + getCount("合计") + ", 附注=" + getCount("附注")
                + ", totalAmount=" + amount.toPlainString() + "}";
    }
}
