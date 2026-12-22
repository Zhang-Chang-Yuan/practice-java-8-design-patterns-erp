package erp.factorymethod.p1;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * CSV 导出器（UTF-8 + BOM）
 */
public class CsvExporter implements Exporter {
    private static final byte[] BOM = new byte[]{(byte) 0xEF, (byte) 0xBB, (byte) 0xBF};

    public String format() {
        // TODO: 返回 csv
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void export(List<String[]> rows, Path target) throws IOException {
        // TODO: 先写 BOM，再按逗号拼接每行；字段含逗号要加引号
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
