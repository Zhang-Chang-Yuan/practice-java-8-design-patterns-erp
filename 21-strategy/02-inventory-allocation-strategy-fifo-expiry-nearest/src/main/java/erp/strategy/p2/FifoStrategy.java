package erp.strategy.p2;

import java.util.Comparator;
import java.util.List;

/** 先进先出：按入库日期升序。 */
public class FifoStrategy implements AllocationStrategy {
    private static final Comparator<StockBatch> BY_INBOUND = new Comparator<StockBatch>() {
        public int compare(StockBatch left, StockBatch right) {
            int cmp = left.getInboundDate().compareTo(right.getInboundDate());
            return cmp != 0 ? cmp : left.getBatchNo().compareTo(right.getBatchNo());
        }
    };

    public List<Allocation> allocate(List<StockBatch> batches, int qty) {
        List<StockBatch> sorted = AllocationSupport.sortedUsable(batches, qty, BY_INBOUND);
        return AllocationSupport.greedy(sorted, qty);
    }

    public String name() {
        return "FIFO";
    }
}
