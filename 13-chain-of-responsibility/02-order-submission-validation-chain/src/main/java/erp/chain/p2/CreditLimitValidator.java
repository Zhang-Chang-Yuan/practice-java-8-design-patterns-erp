package erp.chain.p2;

import java.util.*;

/**
 * 信用额度校验
 */
public class CreditLimitValidator extends AbstractValidator {
    protected void doValidate(OrderContext ctx, List<String> errors) {
        // TODO: 已用 + 本次 > 额度时加错误，消息带超额金额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
