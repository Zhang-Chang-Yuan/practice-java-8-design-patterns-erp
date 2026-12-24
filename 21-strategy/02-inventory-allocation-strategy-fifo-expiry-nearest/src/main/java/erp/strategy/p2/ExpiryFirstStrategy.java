package erp.strategy.p2;

import java.util.Comparator;
import java.util.List;

/** 效期优先：按效期升序，过期批次跳过并警告。 */
public class ExpiryFirstStrategy implements AllocationStrategy {
    private static final Comparator<StockBatch> BY_EXPIRY = new Comparator<StockBatch>() {
        public int compare(StockBatch left, StockBatch right) {
            int cmp = left.getExpiryDate().compareTo(right.getExpiryDate());
            return cmp != 0 ? cmp : left.getBatchNo().compareTo(right.getBatchNo());
        }
    };

    public List<Allocation> allocate(List<StockBatch> batches, int qty) {
        List<StockBatch> sorted = AllocationSupport.sortedUsable(batches, qty, BY_EXPIRY);
        return AllocationSupport.greedy(sorted, qty);
    }

    public String name() {
        return "EXPIRY_FIRST";
    }
}
