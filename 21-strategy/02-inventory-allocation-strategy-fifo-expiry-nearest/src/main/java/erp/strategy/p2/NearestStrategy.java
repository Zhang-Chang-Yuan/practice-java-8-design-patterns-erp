package erp.strategy.p2;

import java.util.Comparator;
import java.util.List;

/** 就近仓优先：按距离升序。 */
public class NearestStrategy implements AllocationStrategy {
    private static final Comparator<StockBatch> BY_DISTANCE = new Comparator<StockBatch>() {
        public int compare(StockBatch left, StockBatch right) {
            int cmp = Integer.compare(left.getDistanceKm(), right.getDistanceKm());
            return cmp != 0 ? cmp : left.getBatchNo().compareTo(right.getBatchNo());
        }
    };

    public List<Allocation> allocate(List<StockBatch> batches, int qty) {
        List<StockBatch> sorted = AllocationSupport.sortedUsable(batches, qty, BY_DISTANCE);
        return AllocationSupport.greedy(sorted, qty);
    }

    public String name() {
        return "NEAREST";
    }
}
