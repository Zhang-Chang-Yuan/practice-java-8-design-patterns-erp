package erp.singleton.p1;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * 全局配置中心验收演示。所有断言失败都会抛 AssertionError，使 run.sh 返回非 0。
 */
public class Demo {
    public static void main(String[] args) throws Exception {
        testConcurrentFirstInitialization();
        testIdentityAndHashCode();
        testReadApis();
        testInvalidValues();
        testReflectionGuard();
        testReloadAndConcurrentReads();
        System.out.println("[PASS] 01-1 全局配置中心全部验收项通过");
    }

    private static void testConcurrentFirstInitialization() throws Exception {
        final int threadCount = 8;
        final CountDownLatch ready = new CountDownLatch(threadCount);
        final CountDownLatch start = new CountDownLatch(1);
        final AppConfig[] results = new AppConfig[threadCount];
        final Throwable[] errors = new Throwable[threadCount];
        Thread[] threads = new Thread[threadCount];

        for (int i = 0; i < threadCount; i++) {
            final int index = i;
            threads[i] = new Thread(new Runnable() {
                public void run() {
                    ready.countDown();
                    try {
                        start.await(5, TimeUnit.SECONDS);
                        results[index] = AppConfig.getInstance();
                    } catch (Throwable t) {
                        errors[index] = t;
                    }
                }
            }, "config-init-" + i);
            threads[i].start();
        }

        check(ready.await(5, TimeUnit.SECONDS), "8 个线程未全部就绪");
        start.countDown();
        for (Thread thread : threads) {
            thread.join(5000);
            check(!thread.isAlive(), thread.getName() + " 等待超时");
        }

        AppConfig first = null;
        for (int i = 0; i < threadCount; i++) {
            check(errors[i] == null, "线程 " + i + " 异常: " + errors[i]);
            check(results[i] != null, "线程 " + i + " 未拿到实例");
            if (first == null) {
                first = results[i];
            } else {
                check(first == results[i], "并发首次初始化拿到了不同实例");
            }
        }
        System.out.println("[PASS] 8 线程并发首次初始化拿到同一实例（初始化日志应只出现一次）");
    }

    private static void testIdentityAndHashCode() {
        AppConfig first = AppConfig.getInstance();
        AppConfig second = AppConfig.getInstance();
        check(first == second, "两次 getInstance() 必须返回同一实例");
        check(first.hashCode() == second.hashCode(), "两次 hashCode 应相同");
        System.out.println("[PASS] getInstance() 身份相同，hashCode=" + first.hashCode());
    }

    private static void testReadApis() {
        AppConfig config = AppConfig.getInstance();
        assertEquals("ERP-CORE", config.get("app.name"), "app.name");
        assertEquals("jdbc:mysql://127.0.0.1:3306/erp", config.get("db.url"), "db.url");
        assertEquals(null, config.get("no.such.key"), "缺失 key 的 get");
        assertEquals("fallback", config.get("no.such.key", "fallback"), "缺失 key 的默认值");
        assertEquals(2, config.getInt("print.copies", 0), "print.copies");
        assertEquals(99, config.getInt("no.such.key", 99), "缺失整数配置默认值");
        check(config.getBoolean("feature.debug", false), "feature.debug 应为 true");
        check(config.getBoolean("no.such.key", true), "缺失布尔配置默认值");

        try {
            config.get(null);
            throw new AssertionError("get(null) 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("key"), "空 key 异常信息应包含 key");
        }

        Map<String, String> all = config.getAll();
        try {
            all.put("x", "y");
            throw new AssertionError("getAll() 应返回只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        System.out.println("[PASS] get/getInt/getBoolean 与只读视图");
    }

    private static void testInvalidValues() {
        AppConfig config = AppConfig.getInstance();
        try {
            config.getInt("tax.default.rate", 0);
            throw new AssertionError("tax.default.rate 不是整数，应抛异常");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("tax.default.rate"), "异常应包含 key");
            check(expected.getMessage().contains("0.13"), "异常应包含原始值");
            check(expected.getCause() instanceof NumberFormatException, "cause 应为 NumberFormatException");
        }
        System.out.println("[PASS] 非整数配置项给出清晰异常");
    }

    private static void testReflectionGuard() throws Exception {
        Constructor<AppConfig> ctor = AppConfig.class.getDeclaredConstructor();
        check(Modifier.isPrivate(ctor.getModifiers()), "AppConfig 构造器必须是 private");
        ctor.setAccessible(true);
        try {
            ctor.newInstance();
            throw new AssertionError("反射调用私有构造器应失败");
        } catch (InvocationTargetException expected) {
            check(expected.getCause() instanceof IllegalStateException,
                    "反射失败 cause 应为 IllegalStateException，实际: " + expected.getCause());
        }
        System.out.println("[PASS] 反射无法创建第二个 AppConfig 实例");
    }

    private static void testReloadAndConcurrentReads() throws Exception {
        final AppConfig config = AppConfig.getInstance();
        final Path file = Paths.get("data/config.properties");
        final byte[] original = Files.readAllBytes(file);
        try {
            final Set<String> badReads = Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());
            final int readerCount = 4;
            final CountDownLatch stop = new CountDownLatch(1);
            Thread[] readers = new Thread[readerCount];
            for (int i = 0; i < readerCount; i++) {
                readers[i] = new Thread(new Runnable() {
                    public void run() {
                        while (true) {
                            String value = config.get("app.name");
                            if (!"ERP-CORE".equals(value)) {
                                badReads.add(String.valueOf(value));
                                return;
                            }
                            try {
                                if (stop.await(1, TimeUnit.MILLISECONDS)) {
                                    return;
                                }
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                                return;
                            }
                        }
                    }
                }, "reload-reader-" + i);
                readers[i].start();
            }

            for (int i = 0; i < 20; i++) {
                config.reload();
            }
            stop.countDown();
            for (Thread reader : readers) {
                reader.join(5000);
            }
            check(badReads.isEmpty(), "reload 并发读出现非预期值: " + badReads);

            List<String> lines = new ArrayList<String>(Files.readAllLines(file, StandardCharsets.UTF_8));
            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).startsWith("print.copies=")) {
                    lines.set(i, "print.copies=5");
                }
            }
            lines.add("test.unicode=中文配置");
            lines.add("test.bool=yes");
            Files.write(file, lines, StandardCharsets.UTF_8);
            config.reload();

            assertEquals(5, config.getInt("print.copies", 0), "reload 后的 print.copies");
            assertEquals("中文配置", config.get("test.unicode"), "reload 后 UTF-8 中文");
            check(config.getBoolean("test.bool", false), "reload 后 yes 布尔值");
            System.out.println("[PASS] reload 原子替换：并发读无空 Map，改文件后读到新值");
        } finally {
            Files.write(file, original);
            config.reload();
        }
        assertEquals(2, config.getInt("print.copies", 0), "恢复文件后 print.copies");
        check(config.get("test.unicode") == null, "恢复文件后测试 key 应消失");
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
