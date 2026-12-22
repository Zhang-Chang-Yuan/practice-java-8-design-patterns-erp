package erp.state.p2;

import java.util.*;

/**
 * 已驳回
 */
public class RejectedState implements PrApplyState {
    public void submit(PurchaseApply apply) {
        // TODO: 允许重新提交 -> SUBMITTED
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void approve(PurchaseApply apply) {
        // TODO: 抛异常（需先提交）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void reject(PurchaseApply apply, String reason) {
        // TODO: 抛异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void close(PurchaseApply apply) {
        // TODO: 切到 CLOSED
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void edit(PurchaseApply apply, String field, String value) {
        // TODO: 允许编辑
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> editableFields() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
