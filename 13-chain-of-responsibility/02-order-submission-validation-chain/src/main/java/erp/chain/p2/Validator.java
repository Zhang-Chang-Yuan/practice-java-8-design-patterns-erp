package erp.chain.p2;

import java.util.*;

/**
 * 校验器
 */
public interface Validator {
    /** TODO: 校验，错误塞进 errors */
    void validate(OrderContext ctx, List<String> errors);

    /** TODO: 校验器名 */
    String name();
}
