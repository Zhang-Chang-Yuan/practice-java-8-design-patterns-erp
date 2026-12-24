package erp.memento.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/** 快照管理（Caretaker）：只存不读，按插入顺序最多保留 3 个。 */
public class SnapshotManager {
    private final LinkedHashMap<String, LedgerMemento> snapshots =
            new LinkedHashMap<String, LedgerMemento>();
    private static final int MAX = 3;

    public void save(String tag, LedgerMemento m) {
        if (tag == null || tag.trim().isEmpty()) {
            throw new IllegalArgumentException("tag 不能为空");
        }
        if (m == null) {
            throw new IllegalArgumentException("memento 不能为空");
        }
        String key = tag.trim();
        // 同 tag 重新保存时刷新到最新位置
        snapshots.remove(key);
        snapshots.put(key, m);
        while (snapshots.size() > MAX) {
            Iterator<String> iterator = snapshots.keySet().iterator();
            if (iterator.hasNext()) {
                iterator.next();
                iterator.remove(); // 删除最旧
            }
        }
    }

    public LedgerMemento get(String tag) {
        if (tag == null) {
            return null;
        }
        return snapshots.get(tag.trim());
    }

    public List<String> tags() {
        return Collections.unmodifiableList(new ArrayList<String>(snapshots.keySet()));
    }

    public int size() {
        return snapshots.size();
    }
}
