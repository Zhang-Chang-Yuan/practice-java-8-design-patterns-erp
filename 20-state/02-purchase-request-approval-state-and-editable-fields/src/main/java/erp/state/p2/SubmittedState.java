package erp.state.p2;

import java.util.*;

/**
 * 审批中
 */
public class SubmittedState implements PrApplyState {
    public void submit(PurchaseApply apply) {
        // TODO: 抛异常（重复提交）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void approve(PurchaseApply apply) {
        // TODO: 切到 APPROVED
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void reject(PurchaseApply apply, String reason) {
        // TODO: 切到 REJECTED 并记录原因
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void close(PurchaseApply apply) {
        // TODO: 切到 CLOSED
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void edit(PurchaseApply apply, String field, String value) {
        // TODO: 抛异常（审批中不能改）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> editableFields() {
        // TODO: 空集合
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
