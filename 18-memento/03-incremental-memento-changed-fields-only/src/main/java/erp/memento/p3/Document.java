package erp.memento.p3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 单据（Originator）：pending 收集未提交变更，commit 生成增量快照。 */
public class Document {
    private final Map<String, String> fields = new LinkedHashMap<String, String>();
    private final List<FieldChange> pending = new ArrayList<FieldChange>();

    public Document() {
    }

    public Document(Map<String, String> initialFields) {
        if (initialFields == null) {
            throw new IllegalArgumentException("initialFields 不能为空");
        }
        for (Map.Entry<String, String> entry : initialFields.entrySet()) {
            if (entry.getKey() == null || entry.getKey().trim().isEmpty()) {
                throw new IllegalArgumentException("字段名不能为空");
            }
            fields.put(entry.getKey().trim(), entry.getValue());
        }
    }

    public void set(String field, String value) {
        if (field == null || field.trim().isEmpty()) {
            throw new IllegalArgumentException("field 不能为空");
        }
        String key = field.trim();
        String oldValue = fields.get(key);
        if (oldValue == null ? value == null : oldValue.equals(value)) {
            return;
        }
        pending.add(new FieldChange(key, oldValue, value));
        if (value == null) {
            fields.remove(key);
        } else {
            fields.put(key, value);
        }
    }

    public String get(String field) {
        if (field == null || field.trim().isEmpty()) {
            throw new IllegalArgumentException("field 不能为空");
        }
        return fields.get(field.trim());
    }

    public IncrementalMemento commit(String operator) {
        IncrementalMemento memento = new IncrementalMemento(operator, System.currentTimeMillis());
        for (FieldChange change : pending) {
            memento.add(change);
        }
        pending.clear();
        return memento;
    }

    /** 正向应用变更（按变更列表顺序）。 */
    public void apply(IncrementalMemento m) {
        if (m == null) {
            throw new IllegalArgumentException("memento 不能为空");
        }
        for (FieldChange change : m.getChanges()) {
            if (change.getNewValue() == null) {
                fields.remove(change.getField());
            } else {
                fields.put(change.getField(), change.getNewValue());
            }
        }
    }

    /** 反向应用变更：倒序恢复，保证同一字段多次变更时最终回到最早 oldValue。 */
    public void revert(IncrementalMemento m) {
        if (m == null) {
            throw new IllegalArgumentException("memento 不能为空");
        }
        List<FieldChange> changes = m.getChanges();
        for (int i = changes.size() - 1; i >= 0; i--) {
            FieldChange change = changes.get(i);
            if (change.getOldValue() == null) {
                fields.remove(change.getField());
            } else {
                fields.put(change.getField(), change.getOldValue());
            }
        }
    }

    public Map<String, String> view() {
        return Collections.unmodifiableMap(new LinkedHashMap<String, String>(fields));
    }

    /** 供 History 做全量重置，不对外暴露内部可变 Map。 */
    public void loadState(Map<String, String> state) {
        if (state == null) {
            throw new IllegalArgumentException("state 不能为空");
        }
        fields.clear();
        for (Map.Entry<String, String> entry : state.entrySet()) {
            fields.put(entry.getKey(), entry.getValue());
        }
        pending.clear();
    }

    Map<String, String> snapshotFields() {
        return new LinkedHashMap<String, String>(fields);
    }
}
