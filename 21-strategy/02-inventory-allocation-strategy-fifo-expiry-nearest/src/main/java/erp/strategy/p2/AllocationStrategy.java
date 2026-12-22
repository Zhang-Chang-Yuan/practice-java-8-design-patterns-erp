package erp.strategy.p2;

import java.util.*;

/**
 * 分配策略
 */
public interface AllocationStrategy {
    /** TODO: 分配 */
    List<Allocation> allocate(List<StockBatch> batches, int qty);

    /** TODO: 策略名 */
    String name();
}
