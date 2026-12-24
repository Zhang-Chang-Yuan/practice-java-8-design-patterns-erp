package erp.strategy.p2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 库存分配策略（FIFO/效期/就近）验收演示。 */
public class Demo {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        List<StockBatch> batches = Arrays.asList(
                new StockBatch("M001", "WH-A", "B1", 50, today.minusDays(100), today.plusDays(200), 30),
                new StockBatch("M001", "WH-B", "B2", 40, today.minusDays(80), today.plusDays(30), 10),
                new StockBatch("M001", "WH-C", "B3", 30, today.minusDays(60), today.plusDays(100), 50),
                new StockBatch("M001", "WH-D", "B4", 60, today.minusDays(20), today.minusDays(1), 1),
                new StockBatch("M001", "WH-E", "B5", 20, today.minusDays(120), today.plusDays(150), 20));

        AllocationService service = new AllocationService();

        // 默认未绑定 -> FIFO
        List<Allocation> fifo = service.allocate("M001", batches, 120);
        check(fifo.toString().equals("[B5:20, B1:50, B2:40, B3:10]"),
                "FIFO 结果不正确: " + fifo);

        service.bindItem("M001", "EXPIRY_FIRST");
        List<Allocation> expiry = service.allocate("M001", batches, 120);
        check(expiry.toString().equals("[B2:40, B3:30, B5:20, B1:30]"),
                "效期优先结果不正确: " + expiry);

        service.bindItem("M001", "NEAREST");
        List<Allocation> nearest = service.allocate("M001", batches, 120);
        check(nearest.toString().equals("[B2:40, B5:20, B1:50, B3:10]"),
                "就近仓结果不正确: " + nearest);

        check(!fifo.toString().equals(expiry.toString())
                        && !fifo.toString().equals(nearest.toString())
                        && !expiry.toString().equals(nearest.toString()),
                "三种策略结果应互不相同");
        assertValidAllocation(fifo, batches, 120);
        assertValidAllocation(expiry, batches, 120);
        assertValidAllocation(nearest, batches, 120);
        check(!containsBatch(fifo, "B4") && !containsBatch(expiry, "B4")
                        && !containsBatch(nearest, "B4"),
                "过期批次 B4 不应被分配");
        System.out.println("[FIFO] " + fifo);
        System.out.println("[EXPIRY_FIRST] " + expiry);
        System.out.println("[NEAREST] " + nearest);
        System.out.println("[PASS] 同一批 5 个批次（含 1 个过期）三种策略组合不同且合法");

        // bindItem 只影响 M001，其它物料仍默认 FIFO
        StockBatch m2Old = new StockBatch("M002", "WH-A", "M2-OLD", 10,
                today.minusDays(10), today.plusDays(100), 90);
        StockBatch m2New = new StockBatch("M002", "WH-B", "M2-NEW", 10,
                today.minusDays(1), today.plusDays(100), 1);
        List<Allocation> other = service.allocate("M002",
                Arrays.asList(m2Old, m2New), 10);
        check(other.toString().equals("[M2-OLD:10]"),
                "未绑定物料 M002 应仍走默认 FIFO，实际=" + other);
        System.out.println("[PASS] bindItem(M001) 不影响其它物料，M002 仍走 FIFO: " + other);

        // 库存不足：可用总量应排除过期批次 = 50+40+30+20 = 140
        try {
            service.allocate("M001", batches, 200);
            throw new AssertionError("库存不足应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("需求=200")
                            && expected.getMessage().contains("可用总量=140"),
                    "异常应含需求与可用总量: " + expected.getMessage());
            System.out.println("[PASS] 库存不足异常: " + expected.getMessage());
        }

        // 非法入参
        try {
            service.allocate("M001", batches, 0);
            throw new AssertionError("qty=0 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            service.bindItem("M001", "NO_SUCH_STRATEGY");
            throw new AssertionError("未知策略应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("FIFO"), "异常应列出支持策略");
        }
        System.out.println("[PASS] 21-2 库存分配策略全部验收项通过");
    }

    private static void assertValidAllocation(List<Allocation> allocations,
                                              List<StockBatch> batches, int required) {
        Map<String, Integer> stockByBatch = new HashMap<String, Integer>();
        for (StockBatch batch : batches) {
            stockByBatch.put(batch.getBatchNo(), Integer.valueOf(batch.getQty()));
        }
        Map<String, Integer> allocated = new LinkedHashMap<String, Integer>();
        int total = 0;
        for (Allocation allocation : allocations) {
            check(allocation.getQty() > 0, "不应出现 qty=0 的分配结果");
            total += allocation.getQty();
            Integer prev = allocated.get(allocation.getBatchNo());
            allocated.put(allocation.getBatchNo(),
                    Integer.valueOf((prev == null ? 0 : prev.intValue()) + allocation.getQty()));
        }
        check(total == required, "分配总量应为 " + required + "，实际=" + total);
        for (Map.Entry<String, Integer> entry : allocated.entrySet()) {
            Integer stock = stockByBatch.get(entry.getKey());
            check(stock != null && entry.getValue().intValue() <= stock.intValue(),
                    "批次 " + entry.getKey() + " 分配量超过库存");
        }
    }

    private static boolean containsBatch(List<Allocation> allocations, String batchNo) {
        for (Allocation allocation : allocations) {
            if (batchNo.equals(allocation.getBatchNo())) {
                return true;
            }
        }
        return false;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
