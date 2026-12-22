package erp.strategy.p1;

import java.util.*;

/**
 * 策略选择器
 */
public class StrategySelector {
    private final Map<String, DiscountStrategy> strategies = new HashMap<String, DiscountStrategy>();

    public StrategySelector() {
        // TODO: 注册 V0~V3 四个等级
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public DiscountStrategy of(String level) {
        // TODO: 未知等级抛 IllegalArgumentException 并列出支持等级
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void register(String level, DiscountStrategy s) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
