package erp.state.p2;

import java.util.*;

/**
 * 采购申请（Context）
 */
public class PurchaseApply {
    private final String applyNo;
    private PrApplyState state;
    private final Map<String, String> fields = new LinkedHashMap<String, String>();
    private final List<String> history = new ArrayList<String>();

    public PurchaseApply(String applyNo) {
        // TODO: 初始 DraftState，初始化 item/amount/reason 三个字段
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void submit() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void approve() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void reject(String reason) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void close() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void edit(String field, String value) {
        // TODO: 委托状态校验
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setState(PrApplyState state, String operator) {
        // TODO: 记录历史
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String get(String field) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> history() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
