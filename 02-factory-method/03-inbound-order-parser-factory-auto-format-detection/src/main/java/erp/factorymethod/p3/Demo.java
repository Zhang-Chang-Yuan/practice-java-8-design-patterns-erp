package erp.factorymethod.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 入库单解析器工厂验收演示。
 */
public class Demo {
    public static void main(String[] args) throws Exception {
        InboundParserFactory factory = new InboundParserFactory();
        List<String> names = factory.parserNames();
        check(names.equals(Arrays.asList("csv", "xml")), "parserNames 应按注册顺序返回 [csv, xml]");
        System.out.println("[PASS] 解析器注册顺序: " + names);

        testXml(factory);
        testCsvBadQuantityAndRenamedFile(factory);
        testUnsupportedFile(factory);
        System.out.println("[PASS] 02-3 入库单解析器工厂全部验收项通过");
    }

    private static void testXml(InboundParserFactory factory) throws IOException {
        Path xmlFile = Paths.get("data/inbound.xml");
        String firstLine = readFirstLine(xmlFile);
        check(new XmlInboundParser().supports(firstLine), "首行 <?xml 应被 XML 解析器识别");

        InboundDoc doc = factory.parse(xmlFile);
        check("IN20261221003".equals(doc.getDocNo()), "XML docNo");
        check("西部重工".equals(doc.getSupplier()), "XML supplier");
        check(doc.getDocDate() != null && doc.getDocDate().toString().equals("2026-12-21"),
                "XML date");
        check(doc.getLines().size() == 2, "XML 应有 2 行明细");
        check("BT20261203".equals(doc.getLines().get(0).getBatchNo()), "XML 第一批次");
        check("NA".equals(doc.getLines().get(1).getBatchNo()), "XML 缺失批次应补 NA");
        check(doc.totalQty().compareTo(new BigDecimal("75")) == 0, "XML 总数量应为 75");
        System.out.println("[PASS] XML 首行识别与解析: docNo=" + doc.getDocNo()
                + ", 行数=" + doc.getLines().size() + ", 总数量=" + doc.totalQty());
    }

    private static void testCsvBadQuantityAndRenamedFile(InboundParserFactory factory) throws Exception {
        Path csvFile = Paths.get("data/inbound.csv");
        String firstLine = readFirstLine(csvFile);
        check(new CsvInboundParser().supports(firstLine), "CSV 表头应被 CSV 解析器识别");
        try {
            factory.parse(csvFile);
            throw new AssertionError("inbound.csv 中数量 -5 应抛异常");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("第 4 行"), "异常信息应包含 第 4 行: " + expected.getMessage());
            check(expected.getMessage().contains("数量必须大于 0"), "异常信息应说明数量问题");
            System.out.println("[PASS] CSV 非法数量定位: " + expected.getMessage());
        }

        Path tempDir = Files.createTempDirectory(Paths.get("target"), "inbound-demo-");
        try {
            Path validCsv = tempDir.resolve("inbound-renamed.txt");
            List<String> validLines = Arrays.asList(
                    "docNo,supplier,item,qty,batch",
                    "IN20261221001,华东机械,M001,120,BT20261201",
                    "IN20261221001,华东机械,M002,80,");
            Files.write(validCsv, validLines, StandardCharsets.UTF_8);

            InboundDoc doc = factory.parse(validCsv);
            check(doc.getLines().size() == 2, "改名后的 CSV 仍应解析出 2 行");
            check("NA".equals(doc.getLines().get(1).getBatchNo()), "空批次应自动填 NA");
            check(doc.totalQty().compareTo(new BigDecimal("200")) == 0, "总数量应为 200");
            System.out.println("[PASS] 内容识别不依赖后缀：.txt 文件解析成功，空批次=NA，总数量="
                    + doc.totalQty());
        } finally {
            deleteRecursively(tempDir);
        }
    }

    private static void testUnsupportedFile(InboundParserFactory factory) throws IOException {
        Path tempDir = Files.createTempDirectory(Paths.get("target"), "inbound-unknown-");
        try {
            Path unknown = tempDir.resolve("unknown.bin");
            Files.write(unknown, Arrays.asList("not a supported document"), StandardCharsets.UTF_8);
            try {
                factory.parse(unknown);
                throw new AssertionError("未知格式应抛 UnsupportedDocumentException");
            } catch (UnsupportedDocumentException expected) {
                check(expected.getMessage().contains("unknown.bin"), "异常消息应包含文件名");
                check(expected.getMessage().contains("csv") && expected.getMessage().contains("xml"),
                        "异常消息应列出支持的解析器");
                System.out.println("[PASS] 未知 .bin 文件异常: " + expected.getMessage());
            }
        } finally {
            deleteRecursively(tempDir);
        }
    }

    private static String readFirstLine(Path file) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            return line == null ? "" : line;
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
            // 清理失败不影响验收
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
