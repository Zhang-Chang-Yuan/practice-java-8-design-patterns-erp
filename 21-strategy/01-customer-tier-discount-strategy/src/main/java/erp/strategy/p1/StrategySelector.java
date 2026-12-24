package erp.strategy.p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** 策略选择器：按客户等级查找策略，未知等级抛异常并列出支持等级。 */
public class StrategySelector {
    private final Map<String, DiscountStrategy> strategies = new LinkedHashMap<String, DiscountStrategy>();

    public StrategySelector() {
        register("V0", new NoDiscountStrategy());
        register("V1", new SilverStrategy());
        register("V2", new GoldStrategy());
        register("V3", new BlackStrategy());
    }

    public DiscountStrategy of(String level) {
        if (level == null || level.trim().isEmpty()) {
            throw new IllegalArgumentException("客户等级不能为空，支持等级: " + supportedLevels());
        }
        String key = level.trim().toUpperCase(Locale.ROOT);
        DiscountStrategy strategy = strategies.get(key);
        if (strategy == null) {
            throw new IllegalArgumentException("未知客户等级: " + level
                    + "，支持等级: " + supportedLevels());
        }
        return strategy;
    }

    public void register(String level, DiscountStrategy s) {
        if (level == null || level.trim().isEmpty()) {
            throw new IllegalArgumentException("level 不能为空");
        }
        if (s == null) {
            throw new IllegalArgumentException("strategy 不能为空");
        }
        strategies.put(level.trim().toUpperCase(Locale.ROOT), s);
    }

    public List<String> supportedLevels() {
        return Collections.unmodifiableList(new ArrayList<String>(strategies.keySet()));
    }
}
