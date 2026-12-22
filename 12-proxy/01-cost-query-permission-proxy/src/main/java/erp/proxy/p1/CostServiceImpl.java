package erp.proxy.p1;

import java.util.*;
import java.math.BigDecimal;
import java.nio.file.*;

/**
 * 真实实现（读 CSV）
 */
public class CostServiceImpl implements CostService {
    private final Map<String, BigDecimal[]> data = new HashMap<String, BigDecimal[]>();
    private final Path file = Paths.get("data/cost.csv");

    public CostServiceImpl() {
        // TODO: 加载成本与售价到内存
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal queryCost(String item) {
        // TODO: 不存在抛 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal queryMargin(String item) {
        // TODO: (售价-成本)/售价，保留 4 位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
