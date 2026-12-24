package erp.state.p2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 采购申请（Context）：状态委托 + 字段读写 + 状态变更历史。 */
public class PurchaseApply {
    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    private final String applyNo;
    private PrApplyState state;
    private final Map<String, String> fields = new LinkedHashMap<String, String>();
    private final List<String> history = new ArrayList<String>();
    private String operator = "system";

    public PurchaseApply(String applyNo) {
        if (applyNo == null || applyNo.trim().isEmpty()) {
            throw new IllegalArgumentException("applyNo 不能为空");
        }
        this.applyNo = applyNo.trim();
        this.state = new DraftState();
        fields.put("item", "");
        fields.put("amount", "0");
        fields.put("reason", "");
    }

    public void submit() {
        state.submit(this);
    }

    public void approve() {
        state.approve(this);
    }

    public void reject(String reason) {
        state.reject(this, reason);
    }

    public void close() {
        state.close(this);
    }

    public void edit(String field, String value) {
        state.edit(this, field, value);
    }

    public void setState(PrApplyState state, String operator) {
        if (state == null) {
            throw new IllegalArgumentException("state 不能为空");
        }
        String oldName = this.state == null ? "无" : this.state.name();
        this.state = state;
        String op = operator == null || operator.trim().isEmpty() ? "system" : operator.trim();
        String entry = LocalDateTime.now().format(TIME_FORMAT) + " | "
                + oldName + " -> " + state.name() + " | 操作人=" + op;
        history.add(entry);
        System.out.println("[采购申请 " + applyNo + "] " + oldName + " -> "
                + state.name() + "（操作人=" + op + "）");
    }

    public String get(String field) {
        if (field == null || field.trim().isEmpty()) {
            throw new IllegalArgumentException("field 不能为空");
        }
        return fields.get(field.trim());
    }

    /** 状态类通过此方法写字段，不直接访问 fields。 */
    public void setField(String field, String value) {
        if (field == null || field.trim().isEmpty()) {
            throw new IllegalArgumentException("field 不能为空");
        }
        fields.put(field.trim(), value == null ? "" : value);
    }

    public List<String> history() {
        return Collections.unmodifiableList(new ArrayList<String>(history));
    }

    public PrApplyState getState() {
        return state;
    }

    public String getApplyNo() {
        return applyNo;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        if (operator == null || operator.trim().isEmpty()) {
            throw new IllegalArgumentException("operator 不能为空");
        }
        this.operator = operator.trim();
    }
}
