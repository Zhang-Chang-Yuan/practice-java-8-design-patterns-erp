package erp.decorator.p3;

import java.util.concurrent.atomic.AtomicInteger;

/** 库存服务装饰器链验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        testProductionOrderAndCacheInvalidation();
        testRetry();
        testRateLimitWindow();
        testRetryReordering();
        testDbAndValidationExceptions();
        System.out.println("[PASS] 09-3 库存服务装饰器链全部验收项通过");
    }

    private static void testProductionOrderAndCacheInvalidation() {
        DbStockService db = new DbStockService();
        db.setFailRate(0);
        CacheDecorator cache = new CacheDecorator(new RetryDecorator(db, 3));
        AuditDecorator audit = new AuditDecorator(cache, "alice");
        StockQueryService production = new RateLimitDecorator(audit, 100);

        for (int i = 0; i < 10; i++) {
            assertEquals(100, production.query("M001", "WH01"), "10 次查询库存应一致");
        }
        assertEquals(1, db.getQueryCalls(), "生产顺序下 10 次查询只应打 1 次数据库");
        assertEquals(10, audit.getLogCount(), "缓存命中时审计仍然每次记录");
        System.out.println("[PASS] 生产顺序 限流→审计→缓存→重试→DB: DB 调用="
                + db.getQueryCalls() + ", 审计日志=" + audit.getLogCount());

        int queryBeforeDeduct = db.getQueryCalls();
        production.deduct("M001", "WH01", 10);
        assertEquals(1, db.getDeductCalls(), "deduct 应穿透到 DB");
        assertEquals(0, cache.cacheSize(), "deduct 后缓存应失效");
        int after = production.query("M001", "WH01");
        assertEquals(90, after, "扣减后库存应为 90");
        assertEquals(queryBeforeDeduct + 1, db.getQueryCalls(), "缓存失效后应重新查 DB");
        System.out.println("[PASS] deduct 不读缓存，扣减后缓存失效并重新回源");
    }

    private static void testRetry() {
        FlakyService flaky = new FlakyService(2, 7);
        RetryDecorator retry = new RetryDecorator(flaky, 3);
        int value = retry.query("M001", "WH01");
        assertEquals(7, value, "重试后应返回成功值");
        assertEquals(3, flaky.calls.get(), "失败 2 次后第 3 次成功，应调用 3 次");
        System.out.println("[PASS] Retry 读操作最多 3 次，实际调用=" + flaky.calls.get());
    }

    private static void testRateLimitWindow() throws Exception {
        CountingService counting = new CountingService(5);
        RateLimitDecorator limiter = new RateLimitDecorator(counting, 2);
        assertEquals(5, limiter.query("M001", "WH01"), "第 1 次应放行");
        assertEquals(5, limiter.query("M001", "WH01"), "第 2 次应放行");
        try {
            limiter.query("M001", "WH01");
            throw new AssertionError("超过每秒 2 次应抛 RateLimitException");
        } catch (RateLimitException expected) {
            // 预期，立即拒绝而非排队
        }
        assertEquals(2, counting.calls.get(), "被限流的请求不应到达底层");
        Thread.sleep(1100L);
        assertEquals(5, limiter.query("M001", "WH01"), "窗口重置后应恢复放行");
        assertEquals(3, counting.calls.get(), "重置后应再调用一次底层");
        System.out.println("[PASS] 限流窗口每秒重置，超限立即抛 RateLimitException");
    }

    private static void testRetryReordering() {
        // 错误顺序：Retry 在 RateLimit 外层，一次失败用户请求的三次重试都经过限流器
        AlwaysFailService wrongBottom = new AlwaysFailService();
        RateLimitDecorator innerLimit = new RateLimitDecorator(wrongBottom, 100);
        RetryDecorator wrongOrder = new RetryDecorator(innerLimit, 3);
        try {
            wrongOrder.query("M001", "WH01");
            throw new AssertionError("下游始终失败应抛异常");
        } catch (RuntimeException expected) {
            // 预期
        }
        int wrongTokens = innerLimit.currentWindowCount();

        // 正确顺序：RateLimit 在最外层，一次用户请求只消耗一个限流令牌
        AlwaysFailService correctBottom = new AlwaysFailService();
        RetryDecorator retryInner = new RetryDecorator(correctBottom, 3);
        RateLimitDecorator outerLimit = new RateLimitDecorator(retryInner, 100);
        try {
            outerLimit.query("M001", "WH01");
            throw new AssertionError("下游始终失败应抛异常");
        } catch (RuntimeException expected) {
            // 预期
        }
        int correctTokens = outerLimit.currentWindowCount();

        check(wrongTokens == 3, "错误顺序下一次用户请求应消耗 3 个限流令牌");
        check(correctTokens == 1, "正确顺序下一次用户请求只消耗 1 个限流令牌");
        System.out.println("[对比] 错误顺序(重试在限流外): 经过限流器 3 次，令牌消耗="
                + wrongTokens + "，底层调用=" + wrongBottom.calls.get());
        System.out.println("[对比] 正确顺序(限流在最外): 经过限流器 1 次，令牌消耗="
                + correctTokens + "，底层调用=" + correctBottom.calls.get());
        System.out.println("[说明] 重试放在限流外层会让一次业务失败放大成 3 次限流判定/流量，"
                + "高并发下迅速耗尽配额，限流形同虚设。");
    }

    private static void testDbAndValidationExceptions() {
        DbStockService db = new DbStockService();
        db.setFailRate(0);
        try {
            db.deduct("M001", "WH01", 1000);
            throw new AssertionError("库存不足应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("库存不足"), "异常信息应说明库存不足");
        }
        try {
            new RateLimitDecorator(db, 0);
            throw new AssertionError("permitsPerSecond=0 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new CacheDecorator(null);
            throw new AssertionError("null delegate 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 库存不足与非法参数异常分支");
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + " 期望=" + expected + " 实际=" + actual);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static final class CountingService implements StockQueryService {
        final AtomicInteger calls = new AtomicInteger();
        private final int value;

        CountingService(int value) {
            this.value = value;
        }

        public int query(String item, String wh) {
            calls.incrementAndGet();
            return value;
        }

        public void deduct(String item, String wh, int qty) {
            calls.incrementAndGet();
        }
    }

    private static final class FlakyService implements StockQueryService {
        final AtomicInteger calls = new AtomicInteger();
        private final int failures;
        private final int value;

        FlakyService(int failures, int value) {
            this.failures = failures;
            this.value = value;
        }

        public int query(String item, String wh) {
            int current = calls.incrementAndGet();
            if (current <= failures) {
                throw new RuntimeException("模拟远程抖动 第 " + current + " 次");
            }
            return value;
        }

        public void deduct(String item, String wh, int qty) {
            calls.incrementAndGet();
        }
    }

    private static final class AlwaysFailService implements StockQueryService {
        final AtomicInteger calls = new AtomicInteger();

        public int query(String item, String wh) {
            calls.incrementAndGet();
            throw new RuntimeException("模拟远程一直失败");
        }

        public void deduct(String item, String wh, int qty) {
            calls.incrementAndGet();
            throw new RuntimeException("模拟远程一直失败");
        }
    }
}
