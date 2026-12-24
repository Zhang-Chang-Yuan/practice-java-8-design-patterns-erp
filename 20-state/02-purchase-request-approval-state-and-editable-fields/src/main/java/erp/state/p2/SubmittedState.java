package erp.state.p2;

import java.util.Collections;
import java.util.Set;

/** 审批中：不可编辑，可审批或关闭。 */
public class SubmittedState implements PrApplyState {
    public void submit(PurchaseApply apply) {
        throw illegal("submit", apply);
    }

    public void approve(PurchaseApply apply) {
        apply.setState(new ApprovedState(), apply.getOperator());
    }

    public void reject(PurchaseApply apply, String reason) {
        apply.setField("reason", reason == null ? "" : reason.trim());
        apply.setState(new RejectedState(), apply.getOperator());
    }

    public void close(PurchaseApply apply) {
        apply.setState(new ClosedState(), apply.getOperator());
    }

    public void edit(PurchaseApply apply, String field, String value) {
        throw new IllegalStateException("当前状态 " + name() + " 不可编辑字段 "
                + field + "，可编辑字段: " + editableFields());
    }

    public String name() {
        return "审批中";
    }

    public Set<String> editableFields() {
        return Collections.emptySet();
    }
}
