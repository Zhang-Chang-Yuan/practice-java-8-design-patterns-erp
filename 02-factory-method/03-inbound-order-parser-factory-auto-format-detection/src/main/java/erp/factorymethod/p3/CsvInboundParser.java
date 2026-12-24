package erp.factorymethod.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * CSV 入库单解析器。表头：docNo,supplier,item,qty,batch。
 * 行号从 1 开始并包含表头，便于与 Excel 行号对齐。
 */
public class CsvInboundParser implements InboundParser {
    private static final String NAME = "csv";

    public String name() {
        return NAME;
    }

    public boolean supports(String firstLine) {
        if (firstLine == null) {
            return false;
        }
        String normalized = stripBom(firstLine).toLowerCase(Locale.ROOT);
        return normalized.contains("docno")
                && normalized.contains("supplier")
                && normalized.contains("item")
                && normalized.contains("qty")
                && normalized.contains("batch");
    }

    public InboundDoc parse(Path file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("file 不能为空");
        }
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                throw new IllegalArgumentException("第 1 行: CSV 文件为空");
            }
            String[] headers = parseCsvLine(stripBom(headerLine), 1);
            Map<String, Integer> indexes = new HashMap<String, Integer>();
            for (int i = 0; i < headers.length; i++) {
                indexes.put(headers[i].trim().toLowerCase(Locale.ROOT), Integer.valueOf(i));
            }
            String[] required = {"docno", "supplier", "item", "qty", "batch"};
            for (String column : required) {
                if (!indexes.containsKey(column)) {
                    throw new IllegalArgumentException("第 1 行: CSV 表头缺少列 [" + column + "]");
                }
            }

            InboundDoc doc = null;
            String line;
            int lineNo = 1;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] values = parseCsvLine(line, lineNo);
                if (values.length != headers.length) {
                    throw new IllegalArgumentException("第 " + lineNo + " 行: 列数不正确，期望 "
                            + headers.length + " 列，实际 " + values.length + " 列");
                }
                String docNo = valueAt(values, indexes, "docno");
                String supplier = valueAt(values, indexes, "supplier");
                String item = valueAt(values, indexes, "item");
                String qtyText = valueAt(values, indexes, "qty");
                String batch = valueAt(values, indexes, "batch");

                if (docNo.trim().isEmpty()) {
                    throw new IllegalArgumentException("第 " + lineNo + " 行: docNo 不能为空");
                }
                if (supplier.trim().isEmpty()) {
                    throw new IllegalArgumentException("第 " + lineNo + " 行: supplier 不能为空");
                }
                if (item.trim().isEmpty()) {
                    throw new IllegalArgumentException("第 " + lineNo + " 行: item 不能为空");
                }
                BigDecimal qty;
                try {
                    qty = new BigDecimal(qtyText.trim());
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("第 " + lineNo + " 行: qty 不是合法数字: "
                            + qtyText, e);
                }

                if (doc == null) {
                    // CSV 没有日期列，docDate 保持 null；docNo 取首条明细行。
                    doc = new InboundDoc(docNo.trim(), supplier.trim(), null);
                }
                doc.addLine(new InboundLine(item.trim(), qty, batch, lineNo));
            }
            if (doc == null) {
                throw new IllegalArgumentException("第 1 行: CSV 文件缺少数据行");
            }
            return doc;
        }
    }

    private static String valueAt(String[] values, Map<String, Integer> indexes, String column) {
        return values[indexes.get(column).intValue()];
    }

    /**
     * 支持双引号包裹、逗号、转义双引号的简易 CSV 行解析。
     */
    private static String[] parseCsvLine(String line, int lineNo) {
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
        if (inQuotes) {
            throw new IllegalArgumentException("第 " + lineNo + " 行: CSV 双引号未闭合");
        }
        fields.add(current.toString());
        return fields.toArray(new String[fields.size()]);
    }

    private static String stripBom(String value) {
        return value.startsWith("\uFEFF") ? value.substring(1) : value;
    }
}
