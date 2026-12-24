package erp.adapter.p1;

import java.util.HashMap;
import java.util.Map;

/** 老库存接口（第三方，不能修改）。 */
public class LegacyStockApi {
    private final Map<String, Integer> inventory = new HashMap<String, Integer>();

    public LegacyStockApi() {
        inventory.put(key("WH01", "M001"), Integer.valueOf(10));
        inventory.put(key("WH01", "M002"), Integer.valueOf(2));
    }

    public LegacyStockApi(Map<String, Integer> initial) {
        if (initial != null) {
            inventory.putAll(initial);
        }
    }

    /**
     * delta 为正表示入库，为负表示扣减。
     * 返回码：0 成功，1 参数错误/物料不存在，2 库存不足。
     */
    public int updateStock(String wh, String item, int delta) {
        if (wh == null || wh.trim().isEmpty() || item == null || item.trim().isEmpty()) {
            return 1;
        }
        String key = key(wh.trim(), item.trim());
        Integer current = inventory.get(key);
        if (current == null) {
            return 1;
        }
        int next = current.intValue() + delta;
        if (next < 0) {
            return 2;
        }
        inventory.put(key, Integer.valueOf(next));
        return 0;
    }

    public int queryStock(String wh, String item) {
        if (wh == null || wh.trim().isEmpty() || item == null || item.trim().isEmpty()) {
            throw new LegacyException("查询参数为空: wh=" + wh + ", item=" + item);
        }
        Integer current = inventory.get(key(wh.trim(), item.trim()));
        if (current == null) {
            throw new LegacyException("物料不存在: wh=" + wh + ", item=" + item);
        }
        return current.intValue();
    }

    private static String key(String wh, String item) {
        return wh + "|" + item;
    }
}
