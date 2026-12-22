package erp.interpreter.p2;

import java.util.*;

/**
 * in 条件
 */
public class InCondition implements Condition {
    private final String field;
    private final List<String> values = new ArrayList<String>();

    public InCondition(String field) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public InCondition add(String v) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean test(Map<String, Object> row) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: field in (a,b)
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
