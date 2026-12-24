package erp.chain.p2;

import java.util.List;

/** 数量 1~9999 校验。 */
public class QtyLimitValidator extends AbstractValidator {
    protected void doValidate(OrderContext ctx, List<String> errors) {
        int qty = ctx.getQty();
        if (qty < 1 || qty > 9999) {
            errors.add("qty 必须在 1~9999 之间，实际=" + qty);
        }
    }
}
