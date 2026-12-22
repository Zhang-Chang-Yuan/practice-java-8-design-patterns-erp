package erp.prototype.p3;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 原型注册表（从 CSV 加载模板）
 */
public class PrototypeRegistry {
    private final Map<String, PromotionPlan> prototypes = new LinkedHashMap<String, PromotionPlan>();
    private final Path source = Paths.get("data/plan-templates.csv");

    public void loadFromFile() {
        // TODO: 解析 CSV（跳过注释行），构建 PromotionPlan 并注册
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void register(String key, PromotionPlan plan) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PromotionPlan create(String key) {
        // TODO: 找不到抛 IllegalArgumentException 并列出已有 key
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> keys() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
