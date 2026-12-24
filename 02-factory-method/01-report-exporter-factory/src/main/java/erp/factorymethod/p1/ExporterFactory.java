package erp.factorymethod.p1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 导出器工厂。固定导出流程由 final 模板方法控制，具体产品由子类工厂方法决定。
 */
public abstract class ExporterFactory {
    /**
     * 工厂方法：子类决定实例化哪种 Exporter。必须是实例方法，不能是 static。
     */
    protected abstract Exporter createExporter();

    /**
     * 固定流程：参数校验 → 创建目录 → 打标题 → 拿产品 → 导出 → 打印耗时。
     * 方法声明 final，禁止子类绕过流程。
     */
    public final void exportReport(String title, List<String[]> rows, Path target) throws IOException {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("报表标题不能为空");
        }
        if (rows == null) {
            throw new IllegalArgumentException("导出数据 rows 不能为空");
        }
        if (target == null) {
            throw new IllegalArgumentException("导出目标 target 不能为空");
        }

        Path parent = target.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        System.out.println("===== " + title.trim() + " =====");

        Exporter exporter = createExporter();
        if (exporter == null) {
            throw new IllegalStateException("具体工厂未创建 Exporter 实例");
        }
        System.out.println("导出格式: " + exporter.format() + "，目标: " + target);

        long start = System.nanoTime();
        exporter.export(rows, target);
        long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
        System.out.println("导出完成: " + target + "，行数=" + rows.size() + "，耗时=" + elapsedMs + " ms");
    }
}
