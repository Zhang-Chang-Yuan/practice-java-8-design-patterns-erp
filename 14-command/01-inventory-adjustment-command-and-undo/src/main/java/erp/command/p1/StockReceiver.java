package erp.command.p1;

import java.util.*;

/**
 * 库存（接收者）
 */
public class StockReceiver {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();

    public StockReceiver() {
        // TODO: 初始化 M001=100
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int get(String item) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void adjust(String item, int delta) {
        // TODO: 结果不能为负，否则抛 IllegalStateException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Map<String, Integer> snapshot() {
        // TODO: 返回副本
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
