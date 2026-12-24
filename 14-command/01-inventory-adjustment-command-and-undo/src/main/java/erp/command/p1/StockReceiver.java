package erp.command.p1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/** 库存接收者。 */
public class StockReceiver {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();

    public StockReceiver() {
        stock.put("M001", Integer.valueOf(100));
    }

    public int get(String item) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        Integer value = stock.get(item.trim());
        return value == null ? 0 : value.intValue();
    }

    public void adjust(String item, int delta) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        String key = item.trim();
        int current = get(key);
        int next = current + delta;
        if (next < 0) {
            throw new IllegalStateException("库存不能为负: item=" + key
                    + ", 当前=" + current + ", delta=" + delta);
        }
        stock.put(key, Integer.valueOf(next));
    }

    public Map<String, Integer> snapshot() {
        return Collections.unmodifiableMap(new HashMap<String, Integer>(stock));
    }
}
