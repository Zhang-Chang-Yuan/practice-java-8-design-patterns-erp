package erp.interpreter.p2;

import java.util.Map;

/** 过滤条件。 */
public interface Condition {
    boolean test(Map<String, Object> row);

    String toString();
}
