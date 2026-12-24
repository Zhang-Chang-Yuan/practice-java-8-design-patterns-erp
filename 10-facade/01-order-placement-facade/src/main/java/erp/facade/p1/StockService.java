package erp.facade.p1;

import java.util.HashMap;
import java.util.Map;

/** 库存中心（子系统）。 */
public class StockService {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();

    public StockService() {
        stock.put(key("WH01", "M001"), Integer.valueOf(10));
        stock.put(key("WH01", "M002"), Integer.valueOf(5));
        stock.put(key("WH02", "M001"), Integer.valueOf(3));
    }

    public void lock(String item, String wh, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("锁库存数量必须大于 0");
        }
        String key = key(wh, item);
        Integer current = stock.get(key);
        int available = current == null ? 0 : current.intValue();
        if (available < qty) {
            throw new IllegalStateException("库存不足: item=" + item + ", wh=" + wh
                    + ", 可用=" + available + ", 需要=" + qty);
        }
        stock.put(key, Integer.valueOf(available - qty));
    }

    public void release(String item, String wh, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("释放库存数量必须大于 0");
        }
        String key = key(wh, item);
        Integer current = stock.get(key);
        stock.put(key, Integer.valueOf((current == null ? 0 : current.intValue()) + qty));
    }

    public int available(String item, String wh) {
        Integer current = stock.get(key(wh, item));
        return current == null ? 0 : current.intValue();
    }

    private static String key(String wh, String item) {
        return wh + "|" + item;
    }
}
