package erp.strategy.p2;

import java.util.List;

/** 库存分配策略：只负责排序与切分，是否够量由 Service 判断。 */
public interface AllocationStrategy {
    List<Allocation> allocate(List<StockBatch> batches, int qty);

    String name();
}
