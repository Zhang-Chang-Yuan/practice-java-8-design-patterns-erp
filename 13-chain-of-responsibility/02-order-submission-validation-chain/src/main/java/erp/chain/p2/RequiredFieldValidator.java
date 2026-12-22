package erp.chain.p2;

import java.util.*;

/**
 * 必填校验
 */
public class RequiredFieldValidator extends AbstractValidator {
    protected void doValidate(OrderContext ctx, List<String> errors) {
        // TODO: 客户/物料/仓库为空时各加一条错误
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
