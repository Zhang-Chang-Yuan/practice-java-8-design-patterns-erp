package erp.decorator.p3;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/** 审计装饰器：无论缓存命中与否都记录调用人、方法、耗时与结果。 */
public class AuditDecorator extends AbstractStockDecorator {
    private final String operator;
    private final AtomicInteger logCount = new AtomicInteger();

    public AuditDecorator(StockQueryService delegate, String operator) {
        super(delegate);
        if (operator == null || operator.trim().isEmpty()) {
            throw new IllegalArgumentException("operator 不能为空");
        }
        this.operator = operator.trim();
    }

    public int query(String item, String wh) {
        long start = System.nanoTime();
        try {
            int result = delegate.query(item, wh);
            log("query", item, wh, null, start, "result=" + result);
            return result;
        } catch (RuntimeException e) {
            log("query", item, wh, null, start, "error=" + e.getMessage());
            throw e;
        }
    }

    public void deduct(String item, String wh, int qty) {
        long start = System.nanoTime();
        try {
            delegate.deduct(item, wh, qty);
            log("deduct", item, wh, Integer.valueOf(qty), start, "result=OK");
        } catch (RuntimeException e) {
            log("deduct", item, wh, Integer.valueOf(qty), start, "error=" + e.getMessage());
            throw e;
        }
    }

    public int getLogCount() {
        return logCount.get();
    }

    private void log(String method, String item, String wh, Integer qty,
                     long startNanos, String result) {
        long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startNanos);
        StringBuilder line = new StringBuilder();
        line.append("[AUDIT] operator=").append(operator)
                .append(", method=").append(method)
                .append(", item=").append(item)
                .append(", wh=").append(wh);
        if (qty != null) {
            line.append(", qty=").append(qty);
        }
        line.append(", elapsed=").append(elapsedMs).append("ms")
                .append(", ").append(result);
        System.out.println(line.toString());
        logCount.incrementAndGet();
    }
}
