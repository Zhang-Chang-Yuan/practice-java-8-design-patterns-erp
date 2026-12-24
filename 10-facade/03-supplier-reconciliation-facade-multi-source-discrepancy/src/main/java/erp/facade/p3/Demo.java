package erp.facade.p3;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.YearMonth;

/** 供应商对账门面验收演示。main 不声明任何 checked 异常。 */
public class Demo {
    public static void main(String[] args) {
        ReconciliationFacade facade = new ReconciliationFacade(new PurchaseClient(), new InvoiceClient());

        // S001：1 条金额差、1 条缺发票、1 条缺入库
        ReconciliationReport s001 = facade.reconcile("S001", YearMonth.of(2026, 12));
        System.out.println("S001 摘要: " + s001.summary());
        check(s001.getDiffs().size() == 3, "S001 应有 3 条差异");
        check(s001.countOf("AMOUNT_DIFF") == 1, "AMOUNT_DIFF 应为 1");
        check(s001.countOf("MISSING_INVOICE") == 1, "MISSING_INVOICE 应为 1");
        check(s001.countOf("MISSING_GRN") == 1, "MISSING_GRN 应为 1");

        DiffItem amountDiff = find(s001, "PO1002");
        check(amountDiff != null && "AMOUNT_DIFF".equals(amountDiff.getType()),
                "PO1002 应为 AMOUNT_DIFF");
        check(amountDiff.getGrnAmount().subtract(amountDiff.getInvoiceAmount())
                        .compareTo(new BigDecimal("50.00")) == 0,
                "PO1002 差额应为 50");
        DiffItem missingInvoice = find(s001, "PO1003");
        check(missingInvoice != null && "MISSING_INVOICE".equals(missingInvoice.getType()),
                "PO1003 应为 MISSING_INVOICE");
        DiffItem missingGrn = find(s001, "PO1004");
        check(missingGrn != null && "MISSING_GRN".equals(missingGrn.getType()),
                "PO1004 应为 MISSING_GRN");

        Path s001File = Paths.get("out/diff-S001-2026-12.csv");
        check(Files.exists(s001File), "应生成 out/diff-S001-2026-12.csv");
        byte[] s001Bytes = readBytes(s001File);
        check(s001Bytes.length > 3 && (s001Bytes[0] & 0xFF) == 0xEF
                        && (s001Bytes[1] & 0xFF) == 0xBB && (s001Bytes[2] & 0xFF) == 0xBF,
                "差异 CSV 应带 UTF-8 BOM，Excel 才能正确打开中文");
        String s001Text = new String(s001Bytes, StandardCharsets.UTF_8);
        check(countLines(s001Text) == 4, "S001 差异 CSV 应有表头 + 3 条差异");
        check(s001Text.contains("PO1002,AMOUNT_DIFF") && s001Text.contains("有入库无发票"),
                "差异 CSV 内容不完整");
        System.out.println("[PASS] S001 生成 3 条差异并写出 Excel 可打开的 CSV");

        // S002：完全匹配
        ReconciliationReport s002 = facade.reconcile("S002", YearMonth.of(2026, 12));
        check(s002.getDiffs().isEmpty(), "S002 应无差异");
        check(s002.summary().contains("合计=0"), "S002 摘要应显示 0 条");
        check(Files.exists(Paths.get("out/diff-S002-2026-12.csv")), "S002 也应生成差异单文件");
        System.out.println("S002 摘要: " + s002.summary());

        // 文件缺失：子系统 IOException 必须翻译为 ReconciliationException，消息含文件名
        ReconciliationFacade missingFacade = new ReconciliationFacade(
                new PurchaseClient(), new InvoiceClient(Paths.get("data/does-not-exist-invoice.csv")));
        try {
            missingFacade.reconcile("S001", YearMonth.of(2026, 12));
            throw new AssertionError("缺失发票文件应抛 ReconciliationException");
        } catch (ReconciliationException expected) {
            check(expected.getMessage().contains("does-not-exist-invoice.csv"),
                    "异常消息应包含文件名，实际=" + expected.getMessage());
            check(expected.getCause() instanceof IOException, "cause 应为 IOException");
            System.out.println("[PASS] 文件缺失异常翻译: " + expected.getMessage());
        }

        System.out.println("[PASS] 10-3 供应商对账门面全部验收项通过");
    }

    private static DiffItem find(ReconciliationReport report, String poNo) {
        for (DiffItem diff : report.getDiffs()) {
            if (poNo.equals(diff.getPoNo())) {
                return diff;
            }
        }
        return null;
    }

    private static byte[] readBytes(Path path) {
        try {
            return Files.readAllBytes(path);
        } catch (IOException e) {
            throw new AssertionError("读取文件失败: " + path, e);
        }
    }

    private static int countLines(String text) {
        int lines = 0;
        for (String line : text.split("\n")) {
            if (!line.trim().isEmpty()) {
                lines++;
            }
        }
        return lines;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
