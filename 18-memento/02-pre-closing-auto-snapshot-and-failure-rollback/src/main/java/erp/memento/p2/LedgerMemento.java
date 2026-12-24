package erp.memento.p2;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** 账套快照（不可变，构造时值拷贝）。 */
public final class LedgerMemento {
    private final Map<String, BigDecimal> balances;
    private final String period;
    private final int version;
    private final long createdAt;

    public LedgerMemento(Map<String, BigDecimal> balances, String period,
                         int version, long createdAt) {
        if (balances == null) {
            throw new IllegalArgumentException("balances 不能为空");
        }
        this.balances = new LinkedHashMap<String, BigDecimal>();
        for (Map.Entry<String, BigDecimal> entry : balances.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new IllegalArgumentException("balances 不能包含 null 科目或金额");
            }
            this.balances.put(entry.getKey(), entry.getValue());
        }
        this.period = period == null ? "" : period;
        this.version = version;
        this.createdAt = createdAt;
    }

    public Map<String, BigDecimal> getBalances() {
        return Collections.unmodifiableMap(balances);
    }

    public String getPeriod() { return period; }
    public int getVersion() { return version; }
    public long getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "LedgerMemento{period='" + period + "', version=" + version
                + ", createdAt=" + createdAt + ", balances=" + balances + "}";
    }
}
