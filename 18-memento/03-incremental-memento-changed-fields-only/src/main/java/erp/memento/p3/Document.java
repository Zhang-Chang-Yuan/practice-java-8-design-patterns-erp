package erp.memento.p3;

import java.util.*;

/**
 * 单据（Originator）
 */
public class Document {
    private final Map<String, String> fields = new LinkedHashMap<String, String>();
    private final List<FieldChange> pending = new ArrayList<FieldChange>();

    public void set(String field, String value) {
        // TODO: 记录 pending 变更并更新字段
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String get(String field) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public IncrementalMemento commit(String operator) {
        // TODO: 把 pending 合并进新快照并清空 pending
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void apply(IncrementalMemento m) {
        // TODO: 正向应用（newValue）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void revert(IncrementalMemento m) {
        // TODO: 反向应用（oldValue），注意倒序
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Map<String, String> view() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
