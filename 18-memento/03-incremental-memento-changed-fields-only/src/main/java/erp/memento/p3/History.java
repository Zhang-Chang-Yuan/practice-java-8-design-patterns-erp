package erp.memento.p3;

import java.util.*;

/**
 * 增量历史
 */
public class History {
    private final List<IncrementalMemento> steps = new ArrayList<IncrementalMemento>();
    private final Map<String, String> initial = new LinkedHashMap<String, String>();

    public void record(IncrementalMemento m) {
        // TODO: 记录初始状态 + 追加步骤
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void restore(Document doc, int step) {
        // TODO: 从初始状态重放到第 step 步（注释说明取舍）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int steps() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
