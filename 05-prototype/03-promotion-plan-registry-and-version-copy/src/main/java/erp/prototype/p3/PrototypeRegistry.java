package erp.prototype.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/** 原型注册表：按 key 保存促销方案原型，create 时返回深克隆副本。 */
public class PrototypeRegistry {
    private final Map<String, PromotionPlan> prototypes =
            new LinkedHashMap<String, PromotionPlan>();
    private final Path source = Paths.get("data/plan-templates.csv");

    /**
     * 从 CSV 加载模板。同一 key 的多行合并为同一个方案的多个规则。
     * CSV 列：key,code,name,start,end,ruleType,threshold,amount。
     */
    public void loadFromFile() {
        Map<String, PromotionPlan> loaded = new LinkedHashMap<String, PromotionPlan>();
        try (BufferedReader reader = Files.newBufferedReader(source, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] cols = trimmed.split(",", -1);
                if (cols[0].trim().equalsIgnoreCase("key")) {
                    continue;
                }
                if (cols.length != 8) {
                    throw new IllegalArgumentException("plan-templates.csv 第 " + lineNo
                            + " 行应有 8 列，实际 " + cols.length + " 列");
                }
                String key = cols[0].trim();
                String code = cols[1].trim();
                String name = cols[2].trim();
                LocalDate start;
                LocalDate end;
                BigDecimal threshold;
                BigDecimal amount;
                try {
                    start = LocalDate.parse(cols[3].trim());
                    end = LocalDate.parse(cols[4].trim());
                    threshold = new BigDecimal(cols[6].trim());
                    amount = new BigDecimal(cols[7].trim());
                } catch (RuntimeException e) {
                    throw new IllegalArgumentException("plan-templates.csv 第 " + lineNo
                            + " 行日期或金额格式非法: " + line, e);
                }
                PromotionRule rule = new PromotionRule(cols[5].trim(), threshold, amount);
                PromotionPlan plan = loaded.get(key);
                if (plan == null) {
                    plan = new PromotionPlan(code, name, start, end);
                    loaded.put(key, plan);
                } else if (!plan.getCode().equals(code) || !plan.getStart().equals(start)
                        || !plan.getEnd().equals(end)) {
                    throw new IllegalArgumentException("plan-templates.csv 第 " + lineNo
                            + " 行与同 key 原型的方案信息不一致: " + key);
                }
                plan.addRule(rule);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("加载促销模板失败: " + source, e);
        }
        prototypes.clear();
        prototypes.putAll(loaded);
    }

    public void register(String key, PromotionPlan plan) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("key 不能为空");
        }
        if (plan == null) {
            throw new IllegalArgumentException("plan 不能为空");
        }
        prototypes.put(key.trim(), plan);
    }

    public PromotionPlan create(String key) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("key 不能为空");
        }
        PromotionPlan prototype = prototypes.get(key.trim());
        if (prototype == null) {
            throw new IllegalArgumentException("找不到原型 [" + key
                    + "]，可用 key: " + prototypes.keySet());
        }
        return prototype.clone();
    }

    public Set<String> keys() {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(prototypes.keySet()));
    }
}
