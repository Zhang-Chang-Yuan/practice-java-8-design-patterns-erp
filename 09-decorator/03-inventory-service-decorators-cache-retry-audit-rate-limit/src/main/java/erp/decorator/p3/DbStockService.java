package erp.decorator.p3;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

/** 真实库存服务（模拟慢查询与远程抖动概率）。 */
public class DbStockService implements StockQueryService {
    private final Map<String, Integer> stock = new ConcurrentHashMap<String, Integer>();
    private volatile double failRate = 0.3;
    private final AtomicInteger queryCalls = new AtomicInteger();
    private final AtomicInteger deductCalls = new AtomicInteger();

    public DbStockService() {
        stock.put(key("M001", "WH01"), Integer.valueOf(100));
        stock.put(key("M002", "WH01"), Integer.valueOf(50));
        stock.put(key("M001", "WH02"), Integer.valueOf(30));
    }

    public int query(String item, String wh) {
        requireItemAndWarehouse(item, wh);
        queryCalls.incrementAndGet();
        try {
            Thread.sleep(50L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("库存查询被中断", e);
        }
        double rate = failRate;
        if (rate > 0 && ThreadLocalRandom.current().nextDouble() < rate) {
            throw new RuntimeException("模拟数据库查询抖动: " + item + "@" + wh);
        }
        Integer value = stock.get(key(item, wh));
        return value == null ? 0 : value.intValue();
    }

    public synchronized void deduct(String item, String wh, int qty) {
        requireItemAndWarehouse(item, wh);
        if (qty <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0: " + qty);
        }
        deductCalls.incrementAndGet();
        String key = key(item, wh);
        Integer current = stock.get(key);
        if (current == null || current.intValue() < qty) {
            throw new IllegalStateException("库存不足: " + item + "@" + wh
                    + " 当前=" + current + ", 请求扣减=" + qty);
        }
        stock.put(key, Integer.valueOf(current.intValue() - qty));
    }

    public void setFailRate(double rate) {
        if (rate < 0 || rate > 1 || Double.isNaN(rate)) {
            throw new IllegalArgumentException("failRate 必须在 [0,1] 内: " + rate);
        }
        this.failRate = rate;
    }

    public int getQueryCalls() {
        return queryCalls.get();
    }

    public int getDeductCalls() {
        return deductCalls.get();
    }

    private static String key(String item, String wh) {
        return wh + "|" + item;
    }

    private static void requireItemAndWarehouse(String item, String wh) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (wh == null || wh.trim().isEmpty()) {
            throw new IllegalArgumentException("wh 不能为空");
        }
    }
}
