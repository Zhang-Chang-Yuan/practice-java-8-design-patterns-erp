package erp.interpreter.p2;

import java.util.*;

/**
 * 条件
 */
public interface Condition {
    /** TODO: 测试一行 */
    boolean test(Map<String, Object> row);

    /** TODO: 可读形式 */
    String toString();
}
