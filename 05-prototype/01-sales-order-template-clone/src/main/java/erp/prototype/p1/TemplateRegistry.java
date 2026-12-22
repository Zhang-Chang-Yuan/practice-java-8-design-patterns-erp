package erp.prototype.p1;

import java.util.*;

/**
 * 模板注册表
 */
public class TemplateRegistry {
    private final Map<String, OrderTemplate> templates = new HashMap<String, OrderTemplate>();

    public void register(String name, OrderTemplate t) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public OrderTemplate createFrom(String name) {
        // TODO: 找不到抛 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> names() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
