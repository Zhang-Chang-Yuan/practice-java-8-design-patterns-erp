package erp.memento.p3;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 增量历史。restore 采用“从初始状态重放”策略：
 * 增量备忘录只保存变更字段，无法仅凭当前值可靠反推跨步骤的所有字段；
 * 从初始快照 + 顺序 apply 到目标步骤结果确定、实现简单、便于校验。
 */
public class History {
    private final List<IncrementalMemento> steps = new ArrayList<IncrementalMemento>();
    private final Map<String, String> initial = new LinkedHashMap<String, String>();

    public void record(IncrementalMemento m) {
        if (m == null) {
            throw new IllegalArgumentException("memento 不能为空");
        }
        steps.add(m);
    }

    /**
     * 首次记录时通过 revert 反推出提交前状态作为初始状态，随后恢复 doc 到提交后状态。
     * 后续记录只追加步骤。
     */
    public void record(Document doc, IncrementalMemento m) {
        if (doc == null || m == null) {
            throw new IllegalArgumentException("doc/memento 不能为空");
        }
        if (initial.isEmpty() && steps.isEmpty()) {
            doc.revert(m);
            initial.putAll(doc.snapshotFields());
            doc.apply(m);
        }
        steps.add(m);
    }

    public void restore(Document doc, int step) {
        if (doc == null) {
            throw new IllegalArgumentException("doc 不能为空");
        }
        if (step < 0 || step > steps.size()) {
            throw new IllegalArgumentException("step 越界: " + step
                    + "，有效范围 0~" + steps.size());
        }
        doc.loadState(initial);
        for (int i = 0; i < step; i++) {
            doc.apply(steps.get(i));
        }
    }

    public int steps() {
        return steps.size();
    }
}
