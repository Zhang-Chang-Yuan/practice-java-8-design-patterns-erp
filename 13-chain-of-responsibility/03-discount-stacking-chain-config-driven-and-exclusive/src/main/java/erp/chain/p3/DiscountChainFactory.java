package erp.chain.p3;

import java.util.*;
import java.nio.file.*;

/**
 * 按配置组装链
 */
public class DiscountChainFactory {
    private final Path file = Paths.get("data/discount-rules.csv");

    public DiscountHandler build(String configKey) {
        // TODO: 按 CSV 里 configKey 对应的顺序组装；未知规则名抛 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> rulesOf(String configKey) {
        // TODO: 返回该配置的规则顺序，便于 Demo 打印
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
