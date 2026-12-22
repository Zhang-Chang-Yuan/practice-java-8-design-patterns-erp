package erp.memento.p2;

import java.util.*;
import java.math.BigDecimal;

/**
 * 账套（Originator）
 */
public class Ledger {
    private final Map<String, BigDecimal> balances = new LinkedHashMap<String, BigDecimal>();
    private String period;
    private int version;

    public void post(String account, BigDecimal amount) {
        // TODO: 累加余额（不存在则初始化为 0）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal balanceOf(String account) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public LedgerMemento snapshot(String tag) {
        // TODO: 复制余额、version++
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void restore(LedgerMemento m) {
        // TODO: 清空并恢复余额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Map<String, BigDecimal> view() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
