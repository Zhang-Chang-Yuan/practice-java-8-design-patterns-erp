package erp.flyweight.p2;

import java.util.ArrayList;
import java.util.List;

/** 报表单元格样式享元验收演示。 */
public class Demo {
    private static final int ROWS = 250;
    private static final int COLS = 400; // 10 万单元格

    public static void main(String[] args) {
        StyleFactory factory = new StyleFactory();
        Sheet sheet = new Sheet();
        sheet.fill(ROWS, COLS, factory);

        check(sheet.cellCount() == 100000, "应生成 10 万个单元格");
        check(sheet.distinctStyles() == 3, "不同样式实例数应为 3，实际=" + sheet.distinctStyles());
        check(factory.poolSize() == 3, "享元池大小应为 3，实际=" + factory.poolSize());
        check(factory.missCount() == 3, "只应 miss 3 次，实际=" + factory.missCount());
        double reuseRate = 1.0 - (double) factory.missCount() / sheet.cellCount();
        System.out.println("[PASS] 10 万单元格仅 3 个 CellStyle，池大小=" + factory.poolSize()
                + "，miss=" + factory.missCount() + "，复用率="
                + String.format("%.5f", reuseRate));

        CellStyle a = factory.get("Arial", "thin", "#FFFFFF", "left");
        CellStyle b = new CellStyle("Arial", "thin", "#FFFFFF", "left");
        check(a.equals(b), "字段相同的样式 equals 应为 true");
        check(a.hashCode() == b.hashCode(), "equals 为 true 时 hashCode 应相同");
        check(a == factory.get("Arial", "thin", "#FFFFFF", "left"),
                "相同样式应从享元池返回同一对象");
        check(factory.poolSize() == 3 && factory.missCount() == 3,
                "再次获取已有样式不应增加池大小或 miss");
        System.out.println("[PASS] CellStyle equals/hashCode 正确，工厂按值复用");

        measureMemory();
        testInvalid();
        System.out.println("示例单元格: " + sheet.firstCell());
        System.out.println("[PASS] 11-2 报表单元格样式享元全部验收项通过");
    }

    private static void measureMemory() {
        long shared = measureCells(false);
        long duplicated = measureCells(true);
        System.out.println("[MEM] 共享样式 10 万单元格约 " + shared
                + " bytes；每格 new 样式约 " + duplicated + " bytes");
        System.out.println("[MEM] 注：Runtime 内存差受 GC/堆扩容影响，仅用于粗略对比。");
    }

    private static long measureCells(boolean newStylePerCell) {
        System.gc();
        try {
            Thread.sleep(60L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        long before = usedMemory();
        List<Cell> cells = new ArrayList<Cell>(100000);
        CellStyle[] shared = {
                new CellStyle("Arial", "thin", "#FFFFFF", "left"),
                new CellStyle("Arial", "thin", "#F5F5F5", "center"),
                new CellStyle("Arial", "bold", "#FFF2CC", "right")
        };
        for (int i = 0; i < 100000; i++) {
            CellStyle style = newStylePerCell
                    ? new CellStyle("Arial", "thin", "#F5F5F5", "center")
                    : shared[i % 3];
            cells.add(new Cell(i / 400, i % 400, String.valueOf(i), style));
        }
        long used = usedMemory() - before;
        if (cells.size() < 0) {
            throw new AssertionError();
        }
        return used;
    }

    private static long usedMemory() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }

    private static void testInvalid() {
        try {
            new CellStyle("Arial", null, "#FFF", "left");
            throw new AssertionError("null 样式的字段应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new Cell(0, 0, "v", null);
            throw new AssertionError("Cell style 为 null 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 样式/Cell 非法参数异常分支");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
