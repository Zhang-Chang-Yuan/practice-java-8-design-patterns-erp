package erp.strategy.p2;

import java.util.*;

/**
 * 分配服务（Context）
 */
public class AllocationService {
    private final Map<String, AllocationStrategy> strategies = new HashMap<String, AllocationStrategy>();
    private final Map<String, String> itemStrategy = new HashMap<String, String>();

    public void registerStrategy(String name, AllocationStrategy s) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void bindItem(String item, String strategyName) {
        // TODO: 按物料绑定，未绑定默认 FIFO
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<Allocation> allocate(String item, List<StockBatch> batches, int qty) {
        // TODO: 过滤本物料 -> 选策略 -> 分配；不足抛异常并给出可用总量
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
