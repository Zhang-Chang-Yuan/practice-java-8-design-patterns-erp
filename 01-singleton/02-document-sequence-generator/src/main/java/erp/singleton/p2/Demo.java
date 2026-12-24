package erp.singleton.p2;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 单据流水号生成器验收演示。
 */
public class Demo {
    public static void main(String[] args) throws Exception {
        testSingletonIdentity();
        Path tempDir = Files.createTempDirectory(Paths.get("target"), "sequence-demo-");
        try {
            testFormatAndCrossDay(tempDir);
            testPeek(tempDir);
            testConcurrentGeneration(tempDir);
            testReloadAndOverflow(tempDir);
            testInvalidInput(tempDir);
        } finally {
            deleteRecursively(tempDir);
        }
        System.out.println("[PASS] 01-2 单据流水号生成器全部验收项通过");
    }

    private static void testSingletonIdentity() {
        SequenceGenerator first = SequenceGenerator.getInstance();
        SequenceGenerator second = SequenceGenerator.getInstance();
        check(first == second, "getInstance() 应返回同一个实例");
        System.out.println("[PASS] SequenceGenerator 单例身份一致");
    }

    private static void testFormatAndCrossDay(Path dir) {
        SequenceStore store = new SequenceStore(dir.resolve("format.properties"));
        SequenceGenerator generator = new SequenceGenerator(store);
        LocalDate day = LocalDate.of(2026, 12, 21);
        assertEquals("SO20261221-0001", generator.nextNo("SO", day), "首次取号");
        assertEquals("SO20261221-0002", generator.nextNo("SO", day), "同日第二次取号");
        assertEquals("PO20261221-0001", generator.nextNo("PO", day), "不同前缀独立计数");
        assertEquals("SO20261222-0001", generator.nextNo("SO", LocalDate.of(2026, 12, 22)), "跨天重新从 0001");
        generator.flush();
        System.out.println("[PASS] 流水号格式、不同前缀分组与跨天重置");
    }

    private static void testPeek(Path dir) {
        SequenceStore store = new SequenceStore(dir.resolve("peek.properties"));
        SequenceGenerator generator = new SequenceGenerator(store);
        LocalDate day = LocalDate.of(2026, 12, 23);

        assertEquals(1, generator.peek("SO", day), "peek 初始值");
        assertEquals(1, generator.peek("SO", day), "peek 不消耗");
        assertEquals(1, generator.peek("SO", day), "peek 连续调用一致");
        assertEquals("SO20261223-0001", generator.nextNo("SO", day), "nextNo 才消耗");
        assertEquals(2, generator.peek("SO", day), "nextNo 后 peek 加一");
        assertEquals("SO20261223-0002", generator.peekNo("SO", day), "peekNo 返回完整下一个号");
        System.out.println("[PASS] peek 连续调用不消耗序号");
    }

    private static void testConcurrentGeneration(Path dir) throws Exception {
        final SequenceStore store = new SequenceStore(dir.resolve("concurrent.properties"));
        final SequenceGenerator generator = new SequenceGenerator(store);
        final LocalDate day = LocalDate.of(2026, 12, 24);
        final int threadCount = 20;
        final int perThread = 200;
        final Set<String> numbers = Collections.newSetFromMap(
                new ConcurrentHashMap<String, Boolean>());
        final AtomicReference<Throwable> failure = new AtomicReference<Throwable>();
        final CountDownLatch ready = new CountDownLatch(threadCount);
        final CountDownLatch start = new CountDownLatch(1);
        Thread[] threads = new Thread[threadCount];

        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(new Runnable() {
                public void run() {
                    ready.countDown();
                    try {
                        start.await(5, TimeUnit.SECONDS);
                        for (int j = 0; j < perThread; j++) {
                            numbers.add(generator.nextNo("SO", day));
                        }
                    } catch (Throwable t) {
                        failure.compareAndSet(null, t);
                    }
                }
            }, "sequence-worker-" + i);
            threads[i].start();
        }

        check(ready.await(5, TimeUnit.SECONDS), "20 个线程未全部就绪");
        start.countDown();
        for (Thread thread : threads) {
            thread.join(15000);
            check(!thread.isAlive(), thread.getName() + " 执行超时");
        }
        check(failure.get() == null, "并发取号异常: " + failure.get());
        check(numbers.size() == 4000, "编号应无重复，实际数量=" + numbers.size());

        generator.flush();
        Map<String, Integer> persisted = store.load();
        assertEquals(Integer.valueOf(4000), persisted.get("SO20261224"), "并发后落盘最大序号");
        System.out.println("[PASS] 20 线程 x 200 次取号无重复，落盘值=4000");
    }

    private static void testReloadAndOverflow(Path dir) throws Exception {
        Path file = dir.resolve("reload.properties");
        Files.write(file, Collections.singletonList("SO20261225=137"), StandardCharsets.UTF_8);
        SequenceStore store = new SequenceStore(file);
        SequenceGenerator generator = new SequenceGenerator(store);
        LocalDate day = LocalDate.of(2026, 12, 25);
        assertEquals("SO20261225-0138", generator.nextNo("SO", day), "从磁盘 137 接续");

        Files.write(file, Collections.singletonList("SO20261225=200"), StandardCharsets.UTF_8);
        generator.reloadFromDisk();
        assertEquals("SO20261225-0201", generator.nextNo("SO", day), "reload 后从 200 接续");

        Files.write(file, Collections.singletonList("SO20261226=9999"), StandardCharsets.UTF_8);
        generator.reloadFromDisk();
        assertEquals("SO20261226-10000", generator.nextNo("SO", LocalDate.of(2026, 12, 26)),
                "超过 9999 应自然增长为 5 位");
        System.out.println("[PASS] reloadFromDisk 接续与超过 9999 不截断");
    }

    private static void testInvalidInput(Path dir) {
        SequenceGenerator generator = new SequenceGenerator(new SequenceStore(dir.resolve("bad.properties")));
        LocalDate day = LocalDate.of(2026, 12, 27);
        expectIllegalArgument(new Runnable() {
            public void run() {
                generator.nextNo(null, day);
            }
        }, "null 前缀");
        expectIllegalArgument(new Runnable() {
            public void run() {
                generator.nextNo("  ", day);
            }
        }, "空白前缀");
        expectIllegalArgument(new Runnable() {
            public void run() {
                generator.peek("SO", null);
            }
        }, "null 日期");
        System.out.println("[PASS] 非法前缀/日期异常分支");
    }

    private static void expectIllegalArgument(Runnable action, String label) {
        try {
            action.run();
            throw new AssertionError(label + " 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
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

    private static void deleteRecursively(Path path) {
        if (path == null || !Files.exists(path)) {
            return;
        }
        try {
            if (Files.isDirectory(path)) {
                List<Path> children = new ArrayList<Path>();
                java.nio.file.DirectoryStream<Path> stream = Files.newDirectoryStream(path);
                try {
                    for (Path child : stream) {
                        children.add(child);
                    }
                } finally {
                    stream.close();
                }
                for (Path child : children) {
                    deleteRecursively(child);
                }
            }
            Files.deleteIfExists(path);
        } catch (Exception ignored) {
            // 测试临时目录清理失败不影响验收结果
        }
    }
}
