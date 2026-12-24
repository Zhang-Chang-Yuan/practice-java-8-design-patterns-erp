package erp.state.p2;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** 草稿：可编辑，可提交。 */
public class DraftState implements PrApplyState {
    private static final Set<String> EDITABLE = Collections.unmodifiableSet(
            new LinkedHashSet<String>(Arrays.asList("item", "amount", "reason")));

    public void submit(PurchaseApply apply) {
        String item = apply.get("item");
        String amount = apply.get("amount");
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalStateException("提交失败: item 为必填，当前状态 " + name());
        }
        if (amount == null || amount.trim().isEmpty()) {
            throw new IllegalStateException("提交失败: amount 为必填，当前状态 " + name());
        }
        try {
            if (new BigDecimal(amount.trim()).compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalStateException("提交失败: amount 必须大于 0，当前状态 " + name());
            }
        } catch (NumberFormatException e) {
            throw new IllegalStateException("提交失败: amount 不是合法数字: " + amount);
        }
        apply.setState(new SubmittedState(), apply.getOperator());
    }

    public void approve(PurchaseApply apply) {
        throw illegal("approve", apply);
    }

    public void reject(PurchaseApply apply, String reason) {
        throw illegal("reject", apply);
    }

    public void close(PurchaseApply apply) {
        apply.setState(new ClosedState(), apply.getOperator());
    }

    public void edit(PurchaseApply apply, String field, String value) {
        ensureEditable(field);
        apply.setField(field, value);
    }

    public String name() {
        return "草稿";
    }

    public Set<String> editableFields() {
        return EDITABLE;
    }

    private void ensureEditable(String field) {
        if (field == null || !EDITABLE.contains(field)) {
            throw new IllegalStateException("当前状态 " + name() + " 不可编辑字段 "
                    + field + "，可编辑字段: " + EDITABLE);
        }
    }
}
