package erp.proxy.p3;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/** 大报表虚拟代理与缓存代理验收演示。 */
public class Demo {
    private static final int ROWS = 1200;

    public static void main(String[] args) {
        testVirtualProxy();
        testCacheIsolation();
        testBoundaries();
        System.out.println("[PASS] 12-3 大报表虚拟代理与缓存代理全部验收项通过");
    }

    private static void testVirtualProxy() {
        // 直接 new：构造函数立即慢初始化
        long directStart = System.nanoTime();
        DbBigReport direct = new DbBigReport(ROWS);
        consumeReport(direct, ROWS);
        long directMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - directStart);
        System.out.println("[TIMING] 直接访问耗时=" + directMs + " ms");

        final AtomicInteger supplierCalls = new AtomicInteger();
        final AtomicReference<DbBigReport> dbRef = new AtomicReference<DbBigReport>();
        Supplier<BigReport> supplier = new Supplier<BigReport>() {
            public BigReport get() {
                supplierCalls.incrementAndGet();
                DbBigReport db = new DbBigReport(ROWS);
                dbRef.set(db);
                return db;
            }
        };
        LazyReportProxy lazy = new LazyReportProxy(supplier);
        check(supplierCalls.get() == 0 && !lazy.isInitialized(),
                "未调用任何方法时不应初始化真实对象");

        long firstStart = System.nanoTime();
        List<String[]> first = lazy.rows(0, 100);
        long firstMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - firstStart);
        check(first.size() == 100, "首次 rows(0,100) 应返回 100 行");
        check(supplierCalls.get() == 1 && lazy.isInitialized(), "首次调用应初始化一次");
        check(firstMs >= 1800, "首次调用应触发约 2000ms 初始化，实际=" + firstMs + "ms");

        long secondStart = System.nanoTime();
        List<String[]> second = lazy.rows(0, 100);
        long secondMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - secondStart);
        check(second.size() == 100, "第二次 rows(0,100) 应返回 100 行");
        check(lazy.totalRows() == ROWS, "懒加载后 totalRows 应为 1200");
        check(secondMs < 500, "第二次调用应几乎为 0ms，实际=" + secondMs + "ms");
        check(supplierCalls.get() == 1, "懒加载只能初始化一次");
        System.out.println("[PASS] 虚拟代理: 未调用不初始化；首次=" + firstMs
                + "ms，第二次=" + secondMs + "ms");
        testCachedProxyWithLazy(lazy, dbRef);
    }

    private static void testCachedProxyWithLazy(LazyReportProxy lazy,
                                                final AtomicReference<DbBigReport> dbRef) {
        CachingReportProxy cached = new CachingReportProxy(lazy);
        cached.rows(0, 100); // miss
        cached.rows(0, 100); // hit
        cached.rows(0, 100); // hit
        cached.rows(0, 100); // hit
        String stats = cached.stats();
        check(stats.contains("hit=3") && stats.contains("miss=1")
                        && stats.contains("hitRate=0.75"),
                "缓存统计应为 hit=3, miss=1, hitRate=0.75，实际=" + stats);
        System.out.println("[CACHE] 四次同 key 访问后 " + stats);

        // exportAll 不缓存：连续两次都必须真正执行
        byte[] firstExport = cached.exportAll();
        byte[] secondExport = cached.exportAll();
        check(firstExport.length > 0 && secondExport.length == firstExport.length,
                "exportAll 应返回完整 CSV 字节");
        check(dbRef.get() != null && dbRef.get().getExportCalls() == 2,
                "exportAll 连续两次都应调用真实实现，不能被缓存");
        System.out.println("[PASS] 缓存代理 stats=" + stats
                + "；exportAll 真实执行次数=" + dbRef.get().getExportCalls());
    }

    private static void testCacheIsolation() {
        final AtomicInteger calls = new AtomicInteger();
        BigReport fast = new BigReport() {
            public List<String[]> rows(int offset, int limit) {
                calls.incrementAndGet();
                return DbBigReport.deepCopy(baseRows());
            }

            public int totalRows() {
                return 3;
            }

            public byte[] exportAll() {
                return new byte[0];
            }
        };
        CachingReportProxy cached = new CachingReportProxy(fast);
        List<String[]> returned = cached.rows(0, 10);
        check(returned.size() == 3, "首次应返回 3 行");
        String originalFirst = returned.get(0)[0];
        returned.get(0)[0] = "HACK";
        returned.clear();

        List<String[]> again = cached.rows(0, 10);
        check(calls.get() == 1, "第二次应命中缓存不再调用真实对象");
        check(again.size() == 3 && originalFirst.equals(again.get(0)[0]),
                "调用方修改返回列表/行后，缓存内容不应受影响");
        System.out.println("[PASS] 缓存 rows 返回深拷贝，调用方修改不污染缓存");
    }

    private static void testBoundaries() {
        DbBigReport db = new DbBigReport(10);
        check(db.rows(100, 10).isEmpty(), "越界 offset 应安全返回空列表");
        check(db.rows(0, 100).size() == 10, "limit 超过总行数应截断返回");
        check(db.rows(0, 0).isEmpty(), "limit=0 应返回空列表");
        try {
            db.rows(-1, 10);
            throw new AssertionError("负 offset 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new LazyReportProxy(null);
            throw new AssertionError("null supplier 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new CachingReportProxy(null);
            throw new AssertionError("null target 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 分页越界与非法参数异常分支");
    }

    private static void consumeReport(BigReport report, int expectedRows) {
        check(report.rows(0, 20).size() == 20, "前 20 行应可获取");
        check(report.totalRows() == expectedRows, "totalRows 应返回 " + expectedRows);
    }

    private static List<String[]> baseRows() {
        return Arrays.asList(
                new String[]{"SO000001", "客户1", "10.50", "2026-12-01"},
                new String[]{"SO000002", "客户2", "21.00", "2026-12-02"},
                new String[]{"SO000003", "客户3", "31.50", "2026-12-03"});
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
