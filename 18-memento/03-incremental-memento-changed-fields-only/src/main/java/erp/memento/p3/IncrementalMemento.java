package erp.memento.p3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 增量快照：同一字段多次变更合并为首次 oldValue + 末次 newValue。 */
public class IncrementalMemento {
    private final List<FieldChange> changes = new ArrayList<FieldChange>();
    private final String operator;
    private final long createdAt;

    public IncrementalMemento(String operator, long createdAt) {
        if (operator == null || operator.trim().isEmpty()) {
            throw new IllegalArgumentException("operator 不能为空");
        }
        this.operator = operator.trim();
        this.createdAt = createdAt;
    }

    public void add(FieldChange change) {
        if (change == null) {
            throw new IllegalArgumentException("change 不能为空");
        }
        for (int i = 0; i < changes.size(); i++) {
            FieldChange existing = changes.get(i);
            if (existing.getField().equals(change.getField())) {
                // 保留首次 oldValue，更新为末次 newValue，并保持首次出现顺序
                changes.set(i, new FieldChange(existing.getField(),
                        existing.getOldValue(), change.getNewValue()));
                return;
            }
        }
        changes.add(change);
    }

    public List<FieldChange> getChanges() {
        return Collections.unmodifiableList(new ArrayList<FieldChange>(changes));
    }

    public String getOperator() { return operator; }
    public long getCreatedAt() { return createdAt; }
    public int size() { return changes.size(); }

    @Override
    public String toString() {
        return "IncrementalMemento{operator='" + operator + "', changes=" + changes + "}";
    }
}
