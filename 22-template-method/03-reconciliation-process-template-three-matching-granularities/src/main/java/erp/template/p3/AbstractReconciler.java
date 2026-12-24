package erp.template.p3;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * 对账流程模板：load -> match -> analyze -> 生成差异单 -> 通知。
 * finally 保证无论匹配是否异常都写审计日志；日志写入失败不覆盖原始业务异常。
 */
public abstract class AbstractReconciler {
    public final ReconciliationReport run(String supplier, YearMonth period) {
        if (supplier == null || supplier.trim().isEmpty()) {
            throw new IllegalArgumentException("supplier 不能为空");
        }
        if (period == null) {
            throw new IllegalArgumentException("period 不能为空");
        }
        final ReconciliationReport report = new ReconciliationReport(supplier, period);
        try {
            load(supplier, period);
            match(report);
            analyze(report);
            if (report.diffCount() > 0) {
                onDiffFound(report);
            }
            if (generateDiffFile()) {
                report.markFileGenerated();
                System.out.println("[差异单] 生成差异单 supplier=" + supplier
                        + ", period=" + period + ", diffs=" + report.diffCount());
            } else {
                System.out.println("[差异单] 按配置跳过生成 supplier=" + supplier);
            }
            if (needNotify()) {
                report.markNotified();
                System.out.println("[通知] 已通知供应商 " + supplier);
            } else {
                System.out.println("[通知] 按配置跳过通知 " + supplier);
            }
        } catch (RuntimeException e) {
            String message = e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
            report.setError(e.getClass().getSimpleName() + ": " + message);
            report.addDiff("执行异常: " + report.getError());
            System.out.println("[对账异常] " + report.getError());
        } finally {
            writeAuditLog(supplier.trim(), period, report);
        }
        return report;
    }

    /** 匹配（不同对账粒度只需覆盖此方法）。 */
    protected abstract void match(ReconciliationReport report);

    protected void load(String supplier, YearMonth period) {
        System.out.println("[加载] supplier=" + supplier + ", period=" + period + " 默认加载数据");
    }

    protected void analyze(ReconciliationReport report) {
        report.sortDiffs();
        System.out.println("[分析] 差异条数=" + report.diffCount());
    }

    protected boolean generateDiffFile() {
        return true;
    }

    protected boolean needNotify() {
        return true;
    }

    protected void onDiffFound(ReconciliationReport report) {
        System.out.println("[差异发现] supplier=" + report.getSupplier()
                + " 共 " + report.diffCount() + " 条差异");
    }

    protected List<ReconciliationData.Row> purchaseRows() {
        return ReconciliationData.purchases();
    }

    protected List<ReconciliationData.Row> invoiceRows() {
        return ReconciliationData.invoices();
    }

    protected Map<String, BigDecimal> sumBy(List<ReconciliationData.Row> rows, String dimension) {
        Map<String, BigDecimal> sums = new TreeMap<String, BigDecimal>();
        for (ReconciliationData.Row row : rows) {
            String key;
            if ("po".equals(dimension)) {
                key = row.getPoNo();
            } else if ("item".equals(dimension)) {
                key = row.getItem();
            } else if ("date".equals(dimension)) {
                key = row.getDate().toString();
            } else {
                throw new IllegalArgumentException("未知汇总维度: " + dimension);
            }
            BigDecimal old = sums.get(key);
            sums.put(key, old == null ? row.getAmount() : old.add(row.getAmount()));
        }
        return sums;
    }

    protected void compareGrouped(ReconciliationReport report,
                                  Map<String, BigDecimal> purchases,
                                  Map<String, BigDecimal> invoices,
                                  String label) {
        Set<String> keys = new TreeSet<String>();
        keys.addAll(purchases.keySet());
        keys.addAll(invoices.keySet());
        for (String key : keys) {
            BigDecimal purchase = purchases.containsKey(key)
                    ? purchases.get(key) : BigDecimal.ZERO;
            BigDecimal invoice = invoices.containsKey(key)
                    ? invoices.get(key) : BigDecimal.ZERO;
            if (purchase.compareTo(invoice) != 0) {
                report.addDiff(label + "=" + key
                        + ", 采购=" + purchase.toPlainString()
                        + ", 发票=" + invoice.toPlainString()
                        + ", 差额=" + purchase.subtract(invoice).toPlainString());
            }
        }
    }

    private void writeAuditLog(String supplier, YearMonth period, ReconciliationReport report) {
        Path dir = Paths.get("out");
        Path file = dir.resolve("recon-" + sanitize(supplier) + "-" + period + ".log");
        try {
            Files.createDirectories(dir);
            StringBuilder sb = new StringBuilder();
            sb.append("supplier=").append(supplier).append('\n');
            sb.append("period=").append(period).append('\n');
            sb.append("diffCount=").append(report.diffCount()).append('\n');
            sb.append("fileGenerated=").append(report.isFileGenerated()).append('\n');
            sb.append("notified=").append(report.isNotified()).append('\n');
            sb.append("error=").append(report.getError() == null ? "<none>" : report.getError())
                    .append('\n');
            sb.append("diffs:\n");
            for (String diff : report.getDiffs()) {
                sb.append("  - ").append(diff).append('\n');
            }
            Files.write(file, sb.toString().getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("[审计日志] 已写入 " + file);
        } catch (IOException e) {
            // 审计日志失败不能覆盖原始业务异常
            System.out.println("[审计日志] 写入失败（不覆盖原始异常）: " + e.getMessage());
        }
    }

    private static String sanitize(String name) {
        return name.replaceAll("[^A-Za-z0-9._-]", "_");
    }
}
