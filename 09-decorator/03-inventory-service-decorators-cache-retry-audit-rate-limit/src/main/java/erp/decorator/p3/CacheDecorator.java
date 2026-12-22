package erp.decorator.p3;

import java.util.*;
import java.util.concurrent.*;

/**
 * 本地缓存装饰器
 */
public class CacheDecorator extends AbstractStockDecorator {
    private final Map<String, CacheEntry> cache = new ConcurrentHashMap<String, CacheEntry>();

    public CacheDecorator(StockQueryService delegate) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int query(String item, String wh) {
        // TODO: 命中未过期直接返回，否则取 delegate 并写入
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void deduct(String item, String wh, int qty) {
        // TODO: 写操作穿透 + 让对应缓存失效
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
