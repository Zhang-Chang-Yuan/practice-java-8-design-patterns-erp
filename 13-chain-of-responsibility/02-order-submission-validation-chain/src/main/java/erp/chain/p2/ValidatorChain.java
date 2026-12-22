package erp.chain.p2;

import java.util.*;

/**
 * 校验链组装器
 */
public class ValidatorChain {
    private final List<Validator> validators = new ArrayList<Validator>();

    public ValidatorChain add(Validator validator) {
        // TODO: 追加并串成链
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public ValidationResult validate(OrderContext ctx, boolean failFast) {
        // TODO: 设置 failFast 后从链头开始跑
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
