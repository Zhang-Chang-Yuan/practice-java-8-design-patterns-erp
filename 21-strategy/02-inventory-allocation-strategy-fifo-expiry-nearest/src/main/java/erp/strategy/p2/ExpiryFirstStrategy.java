package erp.strategy.p2;

import java.util.*;

/**
 * 效期优先
 */
public class ExpiryFirstStrategy implements AllocationStrategy {
    public List<Allocation> allocate(List<StockBatch> batches, int qty) {
        // TODO: 按效期升序；已过期批次跳过（打印警告）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 返回 EXPIRY_FIRST
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
