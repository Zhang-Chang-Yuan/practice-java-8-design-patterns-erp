package erp.strategy.p2;

import java.util.*;

/**
 * 先进先出
 */
public class FifoStrategy implements AllocationStrategy {
    public List<Allocation> allocate(List<StockBatch> batches, int qty) {
        // TODO: 按入库日升序，贪心扣减
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 返回 FIFO
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
