package erp.interpreter.p2;

import java.util.*;

/**
 * 比较条件
 */
public class CompareCondition implements Condition {
    private final String field;
    private final String op;
    private final String value;

    public CompareCondition(String field, String op, String value) {
        // TODO: 校验 op 合法性
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean test(Map<String, Object> row) {
        // TODO: 尝试按数值比较，失败则按字符串比较
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
