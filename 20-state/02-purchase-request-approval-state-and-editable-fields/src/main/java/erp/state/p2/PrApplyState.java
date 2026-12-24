package erp.state.p2;

import java.util.Set;

/** 采购申请状态。 */
public interface PrApplyState {
    void submit(PurchaseApply apply);

    void approve(PurchaseApply apply);

    void reject(PurchaseApply apply, String reason);

    void close(PurchaseApply apply);

    void edit(PurchaseApply apply, String field, String value);

    String name();

    Set<String> editableFields();

    default IllegalStateException illegal(String action, PurchaseApply apply) {
        return new IllegalStateException("当前状态 " + name() + " 不允许操作 " + action
                + "，申请单=" + (apply == null ? "null" : apply.getApplyNo()));
    }
}
