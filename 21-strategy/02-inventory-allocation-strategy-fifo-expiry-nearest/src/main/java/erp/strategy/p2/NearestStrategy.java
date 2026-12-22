package erp.strategy.p2;

import java.util.*;

/**
 * 就近仓优先
 */
public class NearestStrategy implements AllocationStrategy {
    public List<Allocation> allocate(List<StockBatch> batches, int qty) {
        // TODO: 按距离升序
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 返回 NEAREST
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
