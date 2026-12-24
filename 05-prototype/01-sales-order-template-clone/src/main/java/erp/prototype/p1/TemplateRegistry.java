package erp.prototype.p1;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/** 订单模板注册表：按名称保存原型，取用时克隆。 */
public class TemplateRegistry {
    private final Map<String, OrderTemplate> templates =
            new LinkedHashMap<String, OrderTemplate>();

    /** 注册原型。为防外部继续修改模板，保存一份克隆副本。 */
    public void register(String name, OrderTemplate t) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("模板名不能为空");
        }
        if (t == null) {
            throw new IllegalArgumentException("模板不能为空");
        }
        templates.put(name.trim(), t.clone());
    }

    public OrderTemplate createFrom(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("模板名不能为空");
        }
        OrderTemplate prototype = templates.get(name.trim());
        if (prototype == null) {
            throw new IllegalArgumentException("模板不存在: " + name
                    + "，已有模板: " + templates.keySet());
        }
        return prototype.clone();
    }

    public Set<String> names() {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(templates.keySet()));
    }
}
