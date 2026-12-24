package erp.proxy.p2;

import java.util.concurrent.atomic.AtomicInteger;

/** 库存查询真实实现。 */
public class StockQueryServiceImpl implements StockQueryService {
    private final AtomicInteger calls = new AtomicInteger();

    public int queryStock(String item) {
        calls.incrementAndGet();
        System.out.println("[REAL] StockQueryServiceImpl.queryStock item=" + item);
        return 100;
    }

    public int getCalls() {
        return calls.get();
    }
}
