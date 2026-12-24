package erp.state.p3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 转换上下文：订单数据、扩展属性与已执行动作记录。 */
public class TransitionContext {
    private final String orderNo;
    private final BigDecimal amount;
    private final Map<String, String> attrs = new LinkedHashMap<String, String>();
    private final List<String> executedActions = new ArrayList<String>();

    public TransitionContext(String orderNo, BigDecimal amount) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }
        this.orderNo = orderNo.trim();
        this.amount = amount;
    }

    public String get(String key) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("key 不能为空");
        }
        return attrs.get(key.trim());
    }

    public void put(String key, String value) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("key 不能为空");
        }
        attrs.put(key.trim(), value);
    }

    public String getOrderNo() { return orderNo; }
    public BigDecimal getAmount() { return amount; }

    public void recordAction(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("action name 不能为空");
        }
        executedActions.add(name.trim());
    }

    public List<String> getExecutedActions() {
        return Collections.unmodifiableList(new ArrayList<String>(executedActions));
    }
}
