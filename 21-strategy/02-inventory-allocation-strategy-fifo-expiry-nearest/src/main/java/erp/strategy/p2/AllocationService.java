package erp.strategy.p2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 分配服务（Context）：按物料选策略，默认 FIFO；库存不足由 Service 判断。 */
public class AllocationService {
    private final Map<String, AllocationStrategy> strategies =
            new LinkedHashMap<String, AllocationStrategy>();
    private final Map<String, String> itemStrategy = new HashMap<String, String>();

    public AllocationService() {
        registerStrategy("FIFO", new FifoStrategy());
        registerStrategy("EXPIRY_FIRST", new ExpiryFirstStrategy());
        registerStrategy("NEAREST", new NearestStrategy());
    }

    public void registerStrategy(String name, AllocationStrategy s) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("策略名不能为空");
        }
        if (s == null) {
            throw new IllegalArgumentException("策略不能为空");
        }
        strategies.put(name.trim(), s);
    }

    public void bindItem(String item, String strategyName) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (strategyName == null || strategyName.trim().isEmpty()) {
            throw new IllegalArgumentException("strategyName 不能为空");
        }
        String key = strategyName.trim();
        if (!strategies.containsKey(key)) {
            throw new IllegalArgumentException("未知策略: " + strategyName
                    + "，支持策略: " + strategies.keySet());
        }
        itemStrategy.put(item.trim(), key);
    }

    public List<Allocation> allocate(String item, List<StockBatch> batches, int qty) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (batches == null) {
            throw new IllegalArgumentException("batches 不能为空");
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        String wanted = item.trim();
        LocalDate today = LocalDate.now();
        List<StockBatch> itemBatches = new ArrayList<StockBatch>();
        int usableTotal = 0;
        for (StockBatch batch : batches) {
            if (batch == null || !wanted.equals(batch.getItem())) {
                continue;
            }
            itemBatches.add(batch);
            if (!batch.isExpired(today)) {
                usableTotal += batch.getQty();
            }
        }
        if (usableTotal < qty) {
            throw new IllegalStateException("库存不足: item=" + wanted
                    + ", 需求=" + qty + ", 可用总量=" + usableTotal);
        }
        String strategyName = itemStrategy.get(wanted);
        if (strategyName == null) {
            strategyName = "FIFO";
        }
        AllocationStrategy strategy = strategies.get(strategyName);
        if (strategy == null) {
            throw new IllegalStateException("绑定的策略未注册: " + strategyName);
        }
        List<Allocation> result = strategy.allocate(itemBatches, qty);
        int allocated = 0;
        for (Allocation allocation : result) {
            allocated += allocation.getQty();
        }
        if (allocated != qty) {
            throw new IllegalStateException("策略 " + strategy.name() + " 分配总量 " + allocated
                    + " 与需求 " + qty + " 不一致");
        }
        return Collections.unmodifiableList(new ArrayList<Allocation>(result));
    }
}
