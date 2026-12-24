package erp.state.p2;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** 已驳回：可编辑后重新提交。 */
public class RejectedState implements PrApplyState {
    private static final Set<String> EDITABLE = Collections.unmodifiableSet(
            new LinkedHashSet<String>(Arrays.asList("item", "amount", "reason")));

    public void submit(PurchaseApply apply) {
        // 重新提交时清空上次驳回原因（历史轨迹仍保留）
        apply.setField("reason", "");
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
        if (field == null || !EDITABLE.contains(field)) {
            throw new IllegalStateException("当前状态 " + name() + " 不可编辑字段 "
                    + field + "，可编辑字段: " + EDITABLE);
        }
        apply.setField(field, value);
    }

    public String name() {
        return "已驳回";
    }

    public Set<String> editableFields() {
        return EDITABLE;
    }
}
