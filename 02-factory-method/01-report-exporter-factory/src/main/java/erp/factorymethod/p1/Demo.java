package erp.factorymethod.p1;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 报表导出器工厂验收演示。
 */
public class Demo {
    public static void main(String[] args) throws Exception {
        Path input = Paths.get("data/receivable.csv");
        Path csvTarget = Paths.get("out/aging-report.csv");
        Path pdfTarget = Paths.get("out/aging-report.pdf");

        List<String[]> rows = readCsv(input);
        check(rows.size() >= 2, "应收数据应包含表头和至少一行明细");

        ExporterFactory csvFactory = new CsvExporterFactory();
        ExporterFactory pdfFactory = new PdfExporterFactory();
        runExport(csvFactory, "应收账龄表-CSV", rows, csvTarget);
        runExport(pdfFactory, "应收账龄表-PDF", rows, pdfTarget);

        byte[] csvBytes = Files.readAllBytes(csvTarget);
        byte[] pdfBytes = Files.readAllBytes(pdfTarget);
        check(csvBytes.length > 3, "CSV 输出为空");
        check((csvBytes[0] & 0xFF) == 0xEF && (csvBytes[1] & 0xFF) == 0xBB
                && (csvBytes[2] & 0xFF) == 0xBF, "CSV 必须带 UTF-8 BOM");
        check(new String(csvBytes, StandardCharsets.UTF_8).contains("华东机械"),
                "CSV 中文内容应使用 UTF-8 正确写入");
        check(pdfBytes.length >= 8
                && "%PDF-1.4".equals(new String(pdfBytes, 0, 8, StandardCharsets.US_ASCII)),
                "PDF 必须以 %PDF-1.4 开头且不能有 BOM");
        check(!Arrays.equals(csvBytes, pdfBytes), "CSV 与 PDF 输出内容应不同");

        testCsvEscaping();
        testInvalidInput(csvFactory, rows);
        System.out.println("[PASS] 02-1 报表导出器工厂全部验收项通过");
    }

    private static void runExport(ExporterFactory factory, String title,
                                  List<String[]> rows, Path target) throws IOException {
        factory.exportReport(title, rows, target);
    }

    private static List<String[]> readCsv(Path file) throws IOException {
        List<String[]> rows = new ArrayList<String[]>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            boolean first = true;
            while ((line = reader.readLine()) != null) {
                if (first && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                first = false;
                if (line.trim().isEmpty()) {
                    continue;
                }
                rows.add(parseCsvLine(line));
            }
        }
        return rows;
    }

    private static String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<String>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(c);
                }
            } else if (c == '"') {
                inQuotes = true;
            } else if (c == ',') {
                fields.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        fields.add(current.toString());
        return fields.toArray(new String[fields.size()]);
    }

    private static void testCsvEscaping() throws IOException {
        Path file = Paths.get("out/csv-escape-check.csv");
        List<String[]> testRows = new ArrayList<String[]>();
        testRows.add(new String[]{"a,b", "say \"hi\"", "line1\nline2"});
        new CsvExporter().export(testRows, file);
        String content = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);
        check(content.contains("\"a,b\""), "逗号字段应加引号");
        check(content.contains("\"say \"\"hi\"\"\""), "引号应翻倍转义");
        check(content.contains("\"line1\nline2\""), "换行字段应加引号");
        Files.deleteIfExists(file);
        System.out.println("[PASS] CSV 字段转义（逗号/引号/换行）");
    }

    private static void testInvalidInput(ExporterFactory factory, List<String[]> rows) throws IOException {
        Path invalidTarget = Paths.get("out/should-not-exist.csv");
        Files.deleteIfExists(invalidTarget);
        try {
            factory.exportReport("   ", rows, invalidTarget);
            throw new AssertionError("空标题应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("标题"), "异常信息应说明标题非法");
        }
        check(!Files.exists(invalidTarget), "参数校验失败时不应创建目标文件");
        System.out.println("[PASS] 非法标题异常分支");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
