package erp.state.p2;

import java.util.Collections;
import java.util.Set;

/** 已通过：不可编辑，可关闭。 */
public class ApprovedState implements PrApplyState {
    public void submit(PurchaseApply apply) {
        throw illegal("submit", apply);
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
        throw new IllegalStateException("当前状态 " + name() + " 不可编辑字段 "
                + field + "，可编辑字段: " + editableFields());
    }

    public String name() {
        return "已通过";
    }

    public Set<String> editableFields() {
        return Collections.emptySet();
    }
}
