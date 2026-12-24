package erp.chain.p2;

import java.util.List;

/** 必填字段校验。 */
public class RequiredFieldValidator extends AbstractValidator {
    protected void doValidate(OrderContext ctx, List<String> errors) {
        if (isBlank(ctx.getCustomer())) {
            errors.add("customer 不能为空");
        }
        if (isBlank(ctx.getItem())) {
            errors.add("item 不能为空");
        }
        if (isBlank(ctx.getWarehouse())) {
            errors.add("warehouse 不能为空");
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
