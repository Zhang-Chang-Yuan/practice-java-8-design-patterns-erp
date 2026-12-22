package erp.memento.p3;

import java.util.*;

/**
 * 增量快照
 */
public class IncrementalMemento {
    private final List<FieldChange> changes = new ArrayList<FieldChange>();
    private final String operator;
    private final long createdAt;

    public IncrementalMemento(String operator, long createdAt) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void add(FieldChange change) {
        // TODO: 同字段已存在则合并（保留旧 oldValue，更新 newValue）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<FieldChange> getChanges() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getOperator() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int size() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
