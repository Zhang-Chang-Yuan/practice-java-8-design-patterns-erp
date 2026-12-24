package erp.flyweight.p1;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** 物料主数据享元验收演示。 */
public class Demo {
    private static final int LINE_COUNT = 50000;
    private static final int MATERIAL_KIND = 20;
    private static volatile List<MaterialFlyweight> retainedForMeasure;

    public static void main(String[] args) {
        MaterialFactory factory = new MaterialFactory();
        List<OrderLine> lines = new ArrayList<OrderLine>(LINE_COUNT);
        for (int i = 0; i < LINE_COUNT; i++) {
            String code = String.format("M%03d", i % MATERIAL_KIND + 1);
            MaterialFlyweight material = factory.get(code);
            lines.add(new OrderLine(i + 1, material,
                    new BigDecimal("2"), new BigDecimal("10.00")));
        }

        check(lines.size() == 50000, "应生成 5 万个订单行");
        check(factory.cacheSize() == 20, "缓存大小应等于物料种类数 20，实际=" + factory.cacheSize());
        check(lines.get(0).getMaterial() == lines.get(20).getMaterial(),
                "两个订单行引用同一物料时应为同一享元对象");
        check(factory.hitCount() == 49980 && factory.missCount() == 20,
                "命中/未命中计数不正确: hit=" + factory.hitCount() + ", miss=" + factory.missCount());
        check(Math.abs(factory.hitRate() - 0.9996) < 0.0000001,
                "命中率应约为 0.9996，实际=" + factory.hitRate());
        System.out.println("[PASS] 5 万订单行仅 20 个物料享元，cacheSize=" + factory.cacheSize()
                + "，命中率=" + String.format("%.4f", factory.hitRate()));

        testImmutableAndInvalid();
        measureMemory(factory);

        System.out.println("示例订单行: " + lines.get(0)
                + "；同物料复用 == " + (lines.get(0).getMaterial() == lines.get(20).getMaterial()));
        System.out.println("[PASS] 11-1 物料主数据享元全部验收项通过");
    }

    private static void testImmutableAndInvalid() {
        MaterialFactory factory = new MaterialFactory();
        MaterialFlyweight first = factory.get("M001");
        MaterialFlyweight second = factory.get("M001");
        check(first == second, "同一 code 应复用同一个享元");
        for (java.lang.reflect.Method method : MaterialFlyweight.class.getMethods()) {
            check(!method.getName().startsWith("set"), "MaterialFlyweight 不应有 setter: "
                    + method.getName());
        }
        try {
            factory.get("NO_SUCH_MATERIAL");
            throw new AssertionError("未知物料编码应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("NO_SUCH_MATERIAL"), "异常应包含未知编码");
        }
        System.out.println("[PASS] 享元不可变、无 setter、未知编码异常");
    }

    private static void measureMemory(MaterialFactory factory) {
        long sharedBytes = measureMaterialMemory(false);
        long duplicateBytes = measureMaterialMemory(true);
        System.out.println("[MEM] 共享享元 5 万订单行物料引用约 " + sharedBytes
                + " bytes；每行 new 物料约 " + duplicateBytes + " bytes");
        System.out.println("[MEM] 注：Runtime 可用内存测量受 GC、JIT 和堆扩容影响，只作粗略对比，不是精确对象大小。");
        check(sharedBytes <= duplicateBytes,
                "共享享元的内存占用应不高于每行 new 物料（粗略测量）");
        check(factory.cacheSize() == 20, "内存测量不应改变主工厂缓存规模");
    }

    /** 只比较“5 万行所需物料对象”的差异，重复 3 轮取最小值降低堆噪声。 */
    private static long measureMaterialMemory(boolean duplicateMaterial) {
        long best = Long.MAX_VALUE;
        for (int round = 0; round < 3; round++) {
            retainedForMeasure = null;
            System.gc();
            pause();
            long before = usedMemory();
            MaterialFactory localFactory = duplicateMaterial ? null : new MaterialFactory();
            List<MaterialFlyweight> materials = new ArrayList<MaterialFlyweight>(LINE_COUNT);
            for (int i = 0; i < LINE_COUNT; i++) {
                MaterialFlyweight material;
                if (duplicateMaterial) {
                    material = new MaterialFlyweight("M" + (i % 20 + 1),
                            "物料" + (i % 20 + 1), "SPEC", "件", new BigDecimal("0.13"));
                } else {
                    material = localFactory.get("M" + pad3(i % MATERIAL_KIND + 1));
                }
                materials.add(material);
            }
            // 用静态字段保活，并对分配产生的临时垃圾再做一次 GC，只统计存活对象
            retainedForMeasure = materials;
            System.gc();
            pause();
            long used = usedMemory() - before;
            if (materials.size() != LINE_COUNT) {
                throw new AssertionError("测量构建数量错误");
            }
            retainedForMeasure = null;
            if (used < best) {
                best = used;
            }
        }
        return best;
    }

    private static String pad3(int value) {
        if (value < 10) {
            return "00" + value;
        }
        if (value < 100) {
            return "0" + value;
        }
        return String.valueOf(value);
    }

    private static long usedMemory() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }

    private static void pause() {
        try {
            Thread.sleep(60L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
