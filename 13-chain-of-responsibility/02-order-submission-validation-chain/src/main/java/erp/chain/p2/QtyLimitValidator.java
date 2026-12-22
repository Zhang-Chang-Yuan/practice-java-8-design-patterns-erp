package erp.chain.p2;

import java.util.*;

/**
 * 数量校验
 */
public class QtyLimitValidator extends AbstractValidator {
    protected void doValidate(OrderContext ctx, List<String> errors) {
        // TODO: 1~9999 之外加错误，消息带实际值
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
