package erp.memento.p2;

import java.util.*;

/**
 * 快照管理（Caretaker）
 */
public class SnapshotManager {
    private final LinkedHashMap<String, LedgerMemento> snapshots = new LinkedHashMap<String, LedgerMemento>();
    private static final int MAX = 3;

    public void save(String tag, LedgerMemento m) {
        // TODO: 超过 MAX 删最旧（entrySet 第一个）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public LedgerMemento get(String tag) {
        // TODO: 不存在返回 null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> tags() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
