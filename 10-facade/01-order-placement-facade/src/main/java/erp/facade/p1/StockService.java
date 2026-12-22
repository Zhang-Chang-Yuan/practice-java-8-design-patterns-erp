package erp.facade.p1;

import java.util.*;

/**
 * 库存中心（子系统）
 */
public class StockService {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();

    public StockService() {
        // TODO: 初始化库存
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void lock(String item, String wh, int qty) {
        // TODO: 不足抛 IllegalStateException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void release(String item, String wh, int qty) {
        // TODO: 释放锁定量
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int available(String item, String wh) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
