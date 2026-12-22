package erp.factorymethod.p1;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 导出器工厂（模板方法固定导出流程）
 */
public abstract class ExporterFactory {
    /** TODO: 工厂方法：子类决定具体产品 */
    protected abstract Exporter createExporter();

    public final void exportReport(String title, List<String[]> rows, Path target) throws IOException {
        // TODO: 固定流程，内部调用 createExporter()，不要在这里 if/else 判断格式
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
