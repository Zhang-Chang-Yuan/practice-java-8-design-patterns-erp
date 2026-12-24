package erp.proxy.p2;

import java.util.concurrent.atomic.AtomicInteger;

/** 报表服务真实实现：模拟慢方法和可控异常。 */
public class ReportServiceImpl implements ReportService {
    private final AtomicInteger buildCalls = new AtomicInteger();
    private final AtomicInteger refreshCalls = new AtomicInteger();

    public String buildReport(String period) {
        buildCalls.incrementAndGet();
        System.out.println("[REAL] ReportServiceImpl.buildReport period=" + period);
        if ("FAIL".equals(period)) {
            throw new IllegalStateException("模拟报表生成失败: " + period);
        }
        try {
            Thread.sleep(300L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("报表生成被中断", e);
        }
        return "report(" + period + ")-rows=3";
    }

    public void refresh() {
        refreshCalls.incrementAndGet();
        System.out.println("[REAL] ReportServiceImpl.refresh 被调用");
    }

    public int getBuildCalls() {
        return buildCalls.get();
    }

    public int getRefreshCalls() {
        return refreshCalls.get();
    }
}
