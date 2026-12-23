package erp.singleton.p1;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 本题的演示与验收入口。
 *
 * 测试方案（对应 README 第 5 节验收清单）：
 * 1. 两次 getInstance() 返回同一实例，hashCode 相同；
 * 2. 基础读取：已有 key、缺失 key 返回 null、带默认值读取；
 * 3. getInt/getBoolean：合法值、默认值、非法值异常信息；
 * 4. 空 key 防御；
 * 5. 反射调用私有构造器抛 IllegalStateException；
 * 6. 8 个线程同时首次（相对本测试）调用 getInstance()，拿到同一实例；
 * 7. reload() 并发读期间不会读到半成品/空 Map；
 * 8. 修改配置文件后 reload() 读到新值，并覆盖 UTF-8 中文、yes/no/0/1 布尔值；
 * 9. 测试结束后恢复 data/config.properties。
 *
 * 运行：在本题目录执行 ./run.sh
 */
public class Demo {
    private static int passed = 0;
    private static int failed = 0;

    @FunctionalInterface
    private interface TestCase {
        void run() throws Exception;
    }

    public static void main(String[] args) {
        final AppConfig config = AppConfig.getInstance();
        System.out.println("AppConfig hashCode = " + config.hashCode());

        test("1. 两次 getInstance() hashCode 相同", () -> {
            AppConfig first = AppConfig.getInstance();
            AppConfig second = AppConfig.getInstance();
            assertTrue(first == second, "两次 getInstance() 应返回同一实例");
            assertEquals(first.hashCode(), second.hashCode(), "两次 hashCode 应相同");
        });

        test("2. 基础读取：已有 key / 缺失 key / 默认值", () -> {
            assertEquals("ERP-CORE", config.get("app.name"), "读取 app.name");
            assertEquals("jdbc:mysql://127.0.0.1:3306/erp", config.get("db.url"), "读取 db.url");
            assertEquals(null, config.get("no.such.key"), "缺失 key 的 get(key) 约定");
            assertEquals("fallback", config.get("no.such.key", "fallback"), "缺失 key 的默认值");
        });

        test("3. getInt：合法值 / 默认值 / 非整数异常", () -> {
            assertEquals(2, config.getInt("print.copies", 0), "读取 print.copies");
            assertEquals(99, config.getInt("no.such.key", 99), "缺失 key 使用默认值");

            IllegalArgumentException ex = expectThrows(IllegalArgumentException.class,
                    () -> config.getInt("tax.default.rate", 0));
            assertTrue(ex.getMessage().contains("tax.default.rate"), "异常信息应包含 key");
            assertTrue(ex.getMessage().contains("0.13"), "异常信息应包含原始值");
            assertTrue(ex.getCause() instanceof NumberFormatException, "异常 cause 应为 NumberFormatException");
            System.out.println("      getInt 异常信息: " + ex.getMessage());
        });

        test("4. getBoolean：true/false 及缺失默认值", () -> {
            assertEquals(Boolean.TRUE, config.getBoolean("feature.debug", false), "读取 feature.debug");
            assertEquals(Boolean.TRUE, config.getBoolean("no.such.key", true), "缺失 key 使用默认值");
        });

        test("5. 空 key 防御", () -> {
            IllegalArgumentException ex = expectThrows(IllegalArgumentException.class, () -> config.get(null));
            assertTrue(ex.getMessage() != null && ex.getMessage().contains("key"), "异常信息应说明 key 为空");
            expectThrows(IllegalArgumentException.class, () -> config.get(null, "fallback"));
            expectThrows(IllegalArgumentException.class, () -> config.getInt(null, 0));
            expectThrows(IllegalArgumentException.class, () -> config.getBoolean(null, false));
        });

        test("6. 反射调用私有构造器抛 IllegalStateException", () -> {
            Constructor<AppConfig> ctor = AppConfig.class.getDeclaredConstructor();
            ctor.setAccessible(true);
            assertTrue(Modifier.isPrivate(ctor.getModifiers()), "构造器应为 private");

            InvocationTargetException ex = expectThrows(InvocationTargetException.class,
                    () -> ctor.newInstance());
            assertTrue(ex.getCause() instanceof IllegalStateException,
                    "反射创建失败时 cause 应为 IllegalStateException，实际: " + ex.getCause());
            System.out.println("      反射异常信息: " + ex.getCause().getMessage());
        });

        test("7. 8 线程并发 getInstance() 返回同一实例", () -> {
            final int threadCount = 8;
            final CountDownLatch ready = new CountDownLatch(threadCount);
            final CountDownLatch start = new CountDownLatch(1);
            final AppConfig[] got = new AppConfig[threadCount];
            final Throwable[] errors = new Throwable[threadCount];
            Thread[] threads = new Thread[threadCount];

            for (int i = 0; i < threadCount; i++) {
                final int index = i;
                threads[i] = new Thread(() -> {
                    ready.countDown();
                    try {
                        start.await(5, TimeUnit.SECONDS);
                        got[index] = AppConfig.getInstance();
                    } catch (Throwable t) {
                        errors[index] = t;
                    }
                }, "getInstance-" + i);
                threads[i].start();
            }

            assertTrue(ready.await(5, TimeUnit.SECONDS), "8 个线程未能在 5 秒内全部就绪");
            start.countDown();
            for (Thread t : threads) {
                t.join(5000);
                assertFalse(t.isAlive(), t.getName() + " 执行超时");
            }
            for (int i = 0; i < threadCount; i++) {
                assertTrue(errors[i] == null, "线程 " + i + " 抛出异常: " + errors[i]);
                assertTrue(got[i] == config, "线程 " + i + " 拿到了不同实例");
            }
            System.out.println("      8 线程均返回同一实例, identityHashCode="
                    + System.identityHashCode(config));
            System.out.println("      [INFO] AppConfig 未输出初始化日志，无法从运行结果验证“初始化日志只出现一次”。");
        });

        test("8. reload() 并发读期间不出现空 Map", () -> {
            final AtomicBoolean stop = new AtomicBoolean(false);
            final AtomicReference<String> readFailure = new AtomicReference<>();
            final AtomicReference<Throwable> reloadFailure = new AtomicReference<>();
            final int readerCount = 4;
            Thread[] readers = new Thread[readerCount];

            for (int i = 0; i < readerCount; i++) {
                final int index = i;
                readers[i] = new Thread(() -> {
                    while (!stop.get()) {
                        String value = config.get("app.name");
                        if (!"ERP-CORE".equals(value)) {
                            readFailure.compareAndSet(null,
                                    "reader-" + index + " 读到非预期值: " + value);
                            return;
                        }
                    }
                }, "reload-reader-" + i);
                readers[i].start();
            }

            Thread reloader = new Thread(() -> {
                try {
                    for (int i = 0; i < 30; i++) {
                        config.reload();
                    }
                } catch (Throwable t) {
                    reloadFailure.set(t);
                }
            }, "reloader");
            reloader.start();
            reloader.join(10000);
            stop.set(true);
            for (Thread reader : readers) {
                reader.join(5000);
            }

            assertFalse(reloader.isAlive(), "reload 执行超时");
            assertTrue(reloadFailure.get() == null, "reload 抛出异常: " + reloadFailure.get());
            assertTrue(readFailure.get() == null, String.valueOf(readFailure.get()));
            System.out.println("      30 次 reload 期间 4 个读线程未读到空 Map");
        });

        test("9. 修改文件后 reload() 读到新值（UTF-8/布尔别名/非法值）", () -> {
            Path configPath = Paths.get("data/config.properties");
            byte[] original = Files.readAllBytes(configPath);
            try {
                List<String> lines = new ArrayList<>(
                        Files.readAllLines(configPath, StandardCharsets.UTF_8));
                for (int i = 0; i < lines.size(); i++) {
                    String line = lines.get(i);
                    if (line.startsWith("print.copies=")) {
                        lines.set(i, "print.copies=5");
                    } else if (line.startsWith("feature.debug=")) {
                        lines.set(i, "feature.debug=no");
                    }
                }
                lines.add("test.bad.int=abc");
                lines.add("test.bad.bool=maybe");
                lines.add("test.bool.yes=YES");
                lines.add("test.bool.zero=0");
                lines.add("test.unicode=中文配置");
                Files.write(configPath, lines, StandardCharsets.UTF_8);
                config.reload();

                assertEquals(5, config.getInt("print.copies", 0), "reload 后 print.copies");
                assertEquals(Boolean.FALSE, config.getBoolean("feature.debug", true),
                        "reload 后 feature.debug=no");
                assertEquals(Boolean.TRUE, config.getBoolean("test.bool.yes", false),
                        "布尔别名 YES");
                assertEquals(Boolean.FALSE, config.getBoolean("test.bool.zero", true),
                        "布尔别名 0");
                assertEquals("中文配置", config.get("test.unicode", ""), "UTF-8 中文值");

                IllegalArgumentException intEx = expectThrows(IllegalArgumentException.class,
                        () -> config.getInt("test.bad.int", 0));
                assertTrue(intEx.getMessage().contains("test.bad.int")
                        && intEx.getMessage().contains("abc"), "非法整数异常信息不完整");
                IllegalArgumentException boolEx = expectThrows(IllegalArgumentException.class,
                        () -> config.getBoolean("test.bad.bool", false));
                assertTrue(boolEx.getMessage().contains("test.bad.bool")
                        && boolEx.getMessage().contains("maybe"), "非法布尔异常信息不完整");
                System.out.println("      getBoolean 异常信息: " + boolEx.getMessage());
            } finally {
                Files.write(configPath, original);
                config.reload();
            }

            assertEquals(2, config.getInt("print.copies", 0), "恢复文件后 print.copies");
            assertEquals(Boolean.TRUE, config.getBoolean("feature.debug", false),
                    "恢复文件后 feature.debug");
            assertEquals(null, config.get("test.bad.int"), "恢复文件后测试 key 应消失");
        });

        System.out.println("----------------------------------------");
        System.out.println("通过: " + passed + "，失败: " + failed);
        System.out.println("未实现/不可观测项：初始化日志只出现一次（AppConfig 未输出初始化日志）");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void test(String name, TestCase testCase) {
        try {
            testCase.run();
            passed++;
            System.out.println("[PASS] " + name);
        } catch (Throwable t) {
            failed++;
            System.out.println("[FAIL] " + name);
            System.out.println("       " + t);
            StackTraceElement[] stack = t.getStackTrace();
            if (stack.length > 0) {
                System.out.println("       at " + stack[0]);
            }
        }
    }

    private static <T extends Throwable> T expectThrows(Class<T> expectedType, TestCase body) {
        try {
            body.run();
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) {
                return expectedType.cast(t);
            }
            throw new AssertionError("期望异常 " + expectedType.getName()
                    + "，实际抛出 " + t, t);
        }
        throw new AssertionError("期望抛出 " + expectedType.getName() + "，但未抛出异常");
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + " 期望=<" + expected + "> 实际=<" + actual + ">");
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }
}
