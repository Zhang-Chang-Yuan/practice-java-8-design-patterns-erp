package erp.strategy.p2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** 策略共享的排序/过滤/贪心工具，不改变调用方传入列表。 */
final class AllocationSupport {
    private AllocationSupport() {
    }

    static List<StockBatch> sortedUsable(List<StockBatch> batches, int qty,
                                         Comparator<StockBatch> comparator) {
        if (batches == null) {
            throw new IllegalArgumentException("batches 不能为空");
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        if (comparator == null) {
            throw new IllegalArgumentException("comparator 不能为空");
        }
        LocalDate today = LocalDate.now();
        List<StockBatch> usable = new ArrayList<StockBatch>();
        for (StockBatch batch : batches) {
            if (batch == null) {
                continue;
            }
            if (batch.isExpired(today)) {
                System.out.println("[警告] 跳过过期批次: " + batch.getBatchNo()
                        + ", item=" + batch.getItem() + ", expiry=" + batch.getExpiryDate());
                continue;
            }
            usable.add(batch);
        }
        Collections.sort(usable, comparator);
        return usable;
    }

    static List<Allocation> greedy(List<StockBatch> sorted, int qty) {
        List<Allocation> result = new ArrayList<Allocation>();
        int remaining = qty;
        for (StockBatch batch : sorted) {
            if (remaining <= 0) {
                break;
            }
            int take = Math.min(remaining, batch.getQty());
            if (take > 0) {
                result.add(new Allocation(batch.getBatchNo(), take));
                remaining -= take;
            }
        }
        return result;
    }
}
