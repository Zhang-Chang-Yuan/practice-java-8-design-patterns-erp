package erp.memento.p2;

import java.util.*;
import java.math.BigDecimal;

/**
 * 账套快照
 */
public final class LedgerMemento {
    private final Map<String, BigDecimal> balances;
    private final String period;
    private final int version;
    private final long createdAt;

    public LedgerMemento(Map<String, BigDecimal> balances, String period, int version, long createdAt) {
        // TODO: 防御性拷贝
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Map<String, BigDecimal> getBalances() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getPeriod() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int getVersion() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public long getCreatedAt() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
