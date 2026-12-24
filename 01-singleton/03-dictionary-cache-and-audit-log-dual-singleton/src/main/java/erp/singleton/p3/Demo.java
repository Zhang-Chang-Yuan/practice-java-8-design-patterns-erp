package erp.singleton.p3;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 字典缓存与审计日志双单例验收演示。
 */
public class Demo {
    public static void main(String[] args) throws Exception {
        testDictCacheSingletonAndReads();
        testConcurrentDictLoad();
        testUnmodifiableView();
        testConcurrentAuditLog();
        testEnumReflectionProtection();
        System.out.println("[PASS] 01-3 字典缓存与审计日志双单例全部验收项通过");
    }

    private static void testDictCacheSingletonAndReads() {
        DictCache first = DictCache.getInstance();
        DictCache second = DictCache.getInstance();
        check(first == second, "DictCache.getInstance() 应返回同一实例");
        assertEquals("冷轧钢板 1.0mm", first.get("MAT", "M001"), "物料中文名");
        assertEquals("华东机械制造有限公司", first.get("CUS", "C001"), "客户中文名");
        assertEquals(null, first.get("MAT", "NO_SUCH"), "缺失 code 返回 null");
        assertEquals(null, first.get("NO_TYPE", "M001"), "缺失 type 返回 null");
        System.out.println("[PASS] DictCache 单例身份与中文查询");
    }

    private static void testConcurrentDictLoad() throws Exception {
        final DictCache cache = DictCache.getInstance();
        cache.resetForTest();
        final int threadsCount = 10;
        final int queriesPerThread = 100;
        final CountDownLatch ready = new CountDownLatch(threadsCount);
        final CountDownLatch start = new CountDownLatch(1);
        final AtomicReference<Throwable> failure = new AtomicReference<Throwable>();
        Thread[] threads = new Thread[threadsCount];
        for (int i = 0; i < threadsCount; i++) {
            threads[i] = new Thread(new Runnable() {
                public void run() {
                    ready.countDown();
                    try {
                        start.await(5, TimeUnit.SECONDS);
                        for (int j = 0; j < queriesPerThread; j++) {
                            if (cache.get("MAT", "M002") == null) {
                                throw new AssertionError("并发查询不应返回 null");
                            }
                        }
                    } catch (Throwable t) {
                        failure.compareAndSet(null, t);
                    }
                }
            }, "dict-reader-" + i);
            threads[i].start();
        }
        check(ready.await(5, TimeUnit.SECONDS), "字典读取线程未全部就绪");
        start.countDown();
        for (Thread thread : threads) {
            thread.join(5000);
            check(!thread.isAlive(), thread.getName() + " 执行超时");
        }
        check(failure.get() == null, "并发查询异常: " + failure.get());
        assertEquals(1, cache.loadCountForTest(), "1000 次并发 get 应只读一次文件");
        System.out.println("[PASS] 1000 次并发 get 只加载一次字典文件");
    }

    private static void testUnmodifiableView() {
        DictCache cache = DictCache.getInstance();
        Map<String, String> all = cache.getAll("MAT");
        try {
            all.put("M999", "非法写入");
            throw new AssertionError("getAll 返回的 Map 必须是只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        check(cache.getAll("NO_TYPE").isEmpty(), "未知类型应返回空 Map");
        System.out.println("[PASS] getAll 返回只读视图");
    }

    private static void testConcurrentAuditLog() throws Exception {
        AuditLogger.INSTANCE.resetForTest();
        final AuditLogger logger = AuditLogger.INSTANCE;
        final int threadCount = 3;
        final int perThread = 34;
        final CountDownLatch ready = new CountDownLatch(threadCount);
        final CountDownLatch start = new CountDownLatch(1);
        final AtomicReference<Throwable> failure = new AtomicReference<Throwable>();
        Thread[] threads = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            final int threadNo = i + 1;
            threads[i] = new Thread(new Runnable() {
                public void run() {
                    ready.countDown();
                    try {
                        start.await(5, TimeUnit.SECONDS);
                        for (int j = 0; j < perThread; j++) {
                            logger.log("user-" + threadNo, "action-" + threadNo + "-" + j);
                        }
                    } catch (Throwable t) {
                        failure.compareAndSet(null, t);
                    }
                }
            }, "audit-writer-" + i);
            threads[i].start();
        }
        check(ready.await(5, TimeUnit.SECONDS), "审计线程未全部就绪");
        start.countDown();
        for (Thread thread : threads) {
            thread.join(10000);
            check(!thread.isAlive(), thread.getName() + " 执行超时");
        }
        check(failure.get() == null, "并发写审计日志异常: " + failure.get());

        Path file = logger.logFile();
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        assertEquals(102, lines.size(), "3 x 34 条审计日志行数");
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            String[] parts = line.split("\\|", -1);
            assertEquals(3, parts.length, "第 " + (i + 1) + " 行应为 时间|用户|动作: " + line);
            check(!parts[0].trim().isEmpty(), "时间不能为空");
            check(!parts[1].trim().isEmpty(), "用户不能为空");
            check(!parts[2].trim().isEmpty(), "动作不能为空");
        }
        System.out.println("[PASS] 3 线程写入 102 条审计日志，无半行交错：");
        System.out.println("      " + lines.get(0));
    }

    private static void testEnumReflectionProtection() throws Exception {
        Constructor<?>[] constructors = AuditLogger.class.getDeclaredConstructors();
        check(constructors.length == 1, "枚举应有且仅有一个构造器");
        Constructor<?> ctor = constructors[0];
        ctor.setAccessible(true);
        check(Modifier.isPrivate(ctor.getModifiers()), "枚举构造器应为 private");
        try {
            ctor.newInstance("HACK", 0);
            throw new AssertionError("枚举单例不应能被反射创建第二个实例");
        } catch (IllegalArgumentException expected) {
            // JDK 对 enum 反射创建直接抛 IllegalArgumentException
        } catch (java.lang.reflect.InvocationTargetException expected) {
            // 某些实现可能包装异常，同样说明无法成功创建
        }
        check(AuditLogger.INSTANCE == AuditLogger.valueOf("INSTANCE"), "枚举值唯一");
        System.out.println("[PASS] AuditLogger 枚举单例无法被反射创建第二实例");
    }

    private static void assertEquals(Object expected, Object actual, String label) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(label + " 期望 [" + expected + "]，实际 [" + actual + "]");
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
