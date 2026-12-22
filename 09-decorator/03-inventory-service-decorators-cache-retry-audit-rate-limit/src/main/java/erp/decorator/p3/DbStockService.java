package erp.decorator.p3;

import java.util.*;

/**
 * 真实实现（慢 + 可能抖动）
 */
public class DbStockService implements StockQueryService {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();
    private double failRate = 0.3;

    public DbStockService() {
        // TODO: 初始化几条库存数据
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int query(String item, String wh) {
        // TODO: sleep 50ms；按 failRate 随机抛异常；返回库存
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void deduct(String item, String wh, int qty) {
        // TODO: 库存不足抛 IllegalStateException，否则扣减
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setFailRate(double rate) {
        // TODO: 方便 Demo 演示失败重试
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
