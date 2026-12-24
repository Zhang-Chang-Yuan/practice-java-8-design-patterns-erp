package erp.memento.p2;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** 账套（Originator）。 */
public class Ledger {
    private final Map<String, BigDecimal> balances = new LinkedHashMap<String, BigDecimal>();
    private String period = "INIT";
    private int version;

    public void post(String account, BigDecimal amount) {
        if (account == null || account.trim().isEmpty()) {
            throw new IllegalArgumentException("account 不能为空");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        String key = account.trim();
        BigDecimal old = balances.get(key);
        if (old == null) {
            old = BigDecimal.ZERO;
        }
        balances.put(key, old.add(amount));
        version++;
    }

    public BigDecimal balanceOf(String account) {
        if (account == null || account.trim().isEmpty()) {
            throw new IllegalArgumentException("account 不能为空");
        }
        BigDecimal value = balances.get(account.trim());
        return value == null ? BigDecimal.ZERO : value;
    }

    /** 复制余额到不可变备忘录，并推进版本号。 */
    public LedgerMemento snapshot(String tag) {
        if (tag == null || tag.trim().isEmpty()) {
            throw new IllegalArgumentException("tag 不能为空");
        }
        version++;
        return new LedgerMemento(balances, period, version, System.currentTimeMillis());
    }

    public void restore(LedgerMemento m) {
        if (m == null) {
            throw new IllegalArgumentException("memento 不能为空");
        }
        balances.clear();
        for (Map.Entry<String, BigDecimal> entry : m.getBalances().entrySet()) {
            balances.put(entry.getKey(), entry.getValue());
        }
        period = m.getPeriod();
        version = m.getVersion();
    }

    public Map<String, BigDecimal> view() {
        return Collections.unmodifiableMap(new LinkedHashMap<String, BigDecimal>(balances));
    }

    public void beginPeriod(String period) {
        if (period == null || period.trim().isEmpty()) {
            throw new IllegalArgumentException("period 不能为空");
        }
        this.period = period.trim();
        version++;
    }

    public String getPeriod() { return period; }
    public int getVersion() { return version; }
}
