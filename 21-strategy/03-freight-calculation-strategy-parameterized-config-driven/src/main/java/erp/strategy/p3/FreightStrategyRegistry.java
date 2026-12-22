package erp.strategy.p3;

import java.util.*;
import java.nio.file.*;

/**
 * 策略注册表（读配置）
 */
public class FreightStrategyRegistry {
    private final Map<String, FreightStrategy> byCarrier = new LinkedHashMap<String, FreightStrategy>();
    private final Path file = Paths.get("data/freight-rules.csv");

    public void load() {
        // TODO: 解析 CSV，按 strategyCode 构造三个策略之一；未知 code 抛异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public FreightStrategy of(String carrier) {
        // TODO: 不存在抛 IllegalArgumentException 并列出支持承运商
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
