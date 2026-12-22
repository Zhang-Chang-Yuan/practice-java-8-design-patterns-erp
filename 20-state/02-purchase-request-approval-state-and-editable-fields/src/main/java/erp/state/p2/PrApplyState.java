package erp.state.p2;

import java.util.*;

/**
 * 采购申请状态
 */
public interface PrApplyState {
    /** TODO: 提交 */
    void submit(PurchaseApply apply);

    /** TODO: 通过 */
    void approve(PurchaseApply apply);

    /** TODO: 驳回 */
    void reject(PurchaseApply apply, String reason);

    /** TODO: 关闭 */
    void close(PurchaseApply apply);

    /** TODO: 编辑字段 */
    void edit(PurchaseApply apply, String field, String value);

    /** TODO: 状态名 */
    String name();

    /** TODO: 可编辑字段 */
    Set<String> editableFields();
}
