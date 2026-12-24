package erp.observer.p3;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/** 事件总线（异步 + 异常隔离 + 取消订阅）验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        testSync();
        testAsync();
        testAsyncReturnsImmediately();
        testUnsubscribeAndExactMatch();
        testConcurrentSubscribe();
        testValidation();
        System.out.println("[PASS] 19-3 事件总线全部验收项通过");
    }

    private static OrderPaidEvent event() {
        return new OrderPaidEvent("SO1001", new BigDecimal("12000.00"), "华东机械");
    }

    private static void testSync() {
        EventBus bus = new EventBus(false);
        PointsListener points = new PointsListener();
        RiskListener risk = new RiskListener();
        CouponListener coupon = new CouponListener();
        bus.subscribe(OrderPaidEvent.class, points);
        bus.subscribe(OrderPaidEvent.class, risk);
        bus.subscribe(OrderPaidEvent.class, coupon);
        bus.subscribe(OrderPaidEvent.class, points); // 重复订阅应忽略
        check(bus.listenerCount(OrderPaidEvent.class) == 3,
                "重复订阅后监听器数量应为 3，实际=" + bus.listenerCount(OrderPaidEvent.class));

        bus.publish(event());
        check(points.getCallCount() == 1 && points.getTotalPoints() == 12000,
                "积分监听器应执行并累计 12000 分");
        check(risk.getAttemptCount() == 1, "风控监听器应被调用");
        check(coupon.getCallCount() == 1 && coupon.getCouponCount() == 1,
                "风控抛异常后优惠券监听器仍应执行");
        List<String> logs = bus.getLogs();
        check(logs.size() == 1, "应记录 1 条异常隔离日志，实际=" + logs);
        check(logs.get(0).contains("RiskListener") && logs.get(0).contains("风控拦截"),
                "异常日志应包含监听器名与异常信息: " + logs);

        // 没有订阅者的事件不报错
        bus.publish(new Object());
        check(bus.listenerCount(Object.class) == 0, "无订阅者类型计数应为 0");
        System.out.println("[PASS] 同步模式 3 个监听器执行且异常隔离日志=" + logs);
    }

    private static void testAsync() {
        EventBus bus = new EventBus(true);
        PointsListener points = new PointsListener();
        RiskListener risk = new RiskListener();
        CouponListener coupon = new CouponListener();
        bus.subscribe(OrderPaidEvent.class, points);
        bus.subscribe(OrderPaidEvent.class, risk);
        bus.subscribe(OrderPaidEvent.class, coupon);
        check(bus.listenerCount(OrderPaidEvent.class) == 3, "异步总线应注册 3 个监听器");

        bus.publish(event());
        bus.publish(new Object()); // 无订阅者事件也不应报错
        System.out.println("[异步] publish 已返回，等待 shutdown 等待全部任务结束");
        bus.shutdown();

        check(points.getCallCount() == 1 && coupon.getCallCount() == 1
                        && risk.getAttemptCount() == 1,
                "shutdown 后 3 个监听器都应执行过");
        check(bus.getLogs().size() == 1 && bus.getLogs().get(0).contains("RiskListener"),
                "异步模式同样应记录异常隔离日志");
        System.out.println("[PASS] 异步模式 shutdown 后 3 个监听器均已执行，日志="
                + bus.getLogs());
    }

    private static void testAsyncReturnsImmediately() throws Exception {
        EventBus bus = new EventBus(true);
        final CountDownLatch started = new CountDownLatch(1);
        final CountDownLatch release = new CountDownLatch(1);
        final CountDownLatch completed = new CountDownLatch(1);
        bus.subscribe(String.class, new EventListener() {
            public void onEvent(Object event) {
                started.countDown();
                try {
                    release.await(2, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                completed.countDown();
            }

            public String name() {
                return "阻塞监听器";
            }
        });

        long start = System.nanoTime();
        bus.publish("slow-event");
        long elapsedMillis = (System.nanoTime() - start) / 1000000L;
        check(elapsedMillis < 500, "异步 publish 应立即返回，实际耗时=" + elapsedMillis + "ms");
        check(started.await(2, TimeUnit.SECONDS), "异步监听器应已经启动");
        check(completed.getCount() == 1, "publish 返回时监听器不应已执行完");
        release.countDown();
        bus.shutdown();
        check(completed.getCount() == 0, "shutdown 后阻塞监听器应结束");
        System.out.println("[PASS] 异步 publish 立即返回: 耗时=" + elapsedMillis + "ms");
    }

    private static void testUnsubscribeAndExactMatch() {
        EventBus bus = new EventBus(false);
        PointsListener points = new PointsListener();
        CouponListener coupon = new CouponListener();
        bus.subscribe(OrderPaidEvent.class, points);
        bus.subscribe(OrderPaidEvent.class, coupon);
        bus.publish(new OrderPaidEvent("SO2001", new BigDecimal("500.00"), "客户A"));
        check(coupon.getCouponCount() == 1, "退订前优惠券应收到事件");

        bus.unsubscribe(OrderPaidEvent.class, coupon);
        check(bus.listenerCount(OrderPaidEvent.class) == 1,
                "退订后监听器数量应为 1");
        bus.publish(new OrderPaidEvent("SO2002", new BigDecimal("600.00"), "客户B"));
        check(coupon.getCallCount() == 1 && coupon.getCouponCount() == 1,
                "退订后不再收到事件");
        check(points.getCallCount() == 2, "其他监听器仍应收到事件");

        // 精确匹配：订阅父类事件不会收到子类事件
        EventBus exactBus = new EventBus(false);
        PointsListener exactPoints = new PointsListener();
        exactBus.subscribe(OrderPaidEvent.class, exactPoints);
        exactBus.publish(new SpecialPaidEvent("SO-SUB", new BigDecimal("100.00"), "客户C"));
        check(exactPoints.getCallCount() == 0,
                "精确匹配下，订阅父类不应收到子类事件");
        exactBus.publish(new OrderPaidEvent("SO-BASE", new BigDecimal("100.00"), "客户C"));
        check(exactPoints.getCallCount() == 1, "父类事件本身应正常收到");
        System.out.println("[PASS] unsubscribe 生效；事件类型精确匹配（子类不误触发父类监听器）");
    }

    private static void testConcurrentSubscribe() throws Exception {
        final EventBus bus = new EventBus(false);
        final int count = 20;
        final CountDownLatch done = new CountDownLatch(count);
        ExecutorService executor = Executors.newFixedThreadPool(4);
        for (int i = 0; i < count; i++) {
            final int id = i;
            executor.submit(new Runnable() {
                public void run() {
                    bus.subscribe(OrderPaidEvent.class, new EventListener() {
                        public void onEvent(Object event) {
                        }

                        public String name() {
                            return "并发监听器-" + id;
                        }
                    });
                    done.countDown();
                }
            });
        }
        check(done.await(5, TimeUnit.SECONDS), "并发订阅应在超时内完成");
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
        check(bus.listenerCount(OrderPaidEvent.class) == count,
                "并发订阅后 listenerCount 应为 " + count
                        + "，实际=" + bus.listenerCount(OrderPaidEvent.class));
        System.out.println("[PASS] 并发订阅 " + count + " 个监听器后 listenerCount="
                + bus.listenerCount(OrderPaidEvent.class));
    }

    private static void testValidation() {
        EventBus bus = new EventBus(false);
        try {
            bus.subscribe(null, new PointsListener());
            throw new AssertionError("null 事件类型应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            bus.subscribe(OrderPaidEvent.class, null);
            throw new AssertionError("null listener 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            bus.publish(null);
            throw new AssertionError("null event 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
    }

    private static final class SpecialPaidEvent extends OrderPaidEvent {
        SpecialPaidEvent(String orderNo, BigDecimal amount, String customer) {
            super(orderNo, amount, customer);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
