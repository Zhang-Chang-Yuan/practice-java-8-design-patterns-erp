package erp.facade.p3;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** 供应商对账门面：加载数据、按 PO 汇总比对、落盘差异单。 */
public class ReconciliationFacade {
    private static final BigDecimal TOLERANCE = new BigDecimal("0.01");

    private final PurchaseClient purchase;
    private final InvoiceClient invoice;

    public ReconciliationFacade(PurchaseClient p, InvoiceClient i) {
        if (p == null || i == null) {
            throw new IllegalArgumentException("数据源客户端不能为空");
        }
        this.purchase = p;
        this.invoice = i;
    }

    public ReconciliationReport reconcile(String supplierCode, YearMonth period) {
        if (supplierCode == null || supplierCode.trim().isEmpty()) {
            throw new ReconciliationException("供应商编码不能为空");
        }
        if (period == null) {
            throw new ReconciliationException("账期不能为空");
        }
        String supplier = supplierCode.trim();
        if (!supplier.matches("[A-Za-z0-9_-]+")) {
            throw new ReconciliationException("供应商编码非法: " + supplierCode);
        }

        List<PurchaseRecord> purchases;
        List<InvoiceRecord> invoices;
        try {
            purchases = purchase.load(supplier, period);
            invoices = invoice.load(supplier, period);
        } catch (ReconciliationException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new ReconciliationException("加载对账数据失败: " + e.getMessage(), e);
        }

        Map<String, BigDecimal> grnByPo = new LinkedHashMap<String, BigDecimal>();
        for (PurchaseRecord record : purchases) {
            BigDecimal sum = grnByPo.get(record.getPoNo());
            grnByPo.put(record.getPoNo(), sum == null ? record.getAmount()
                    : sum.add(record.getAmount()));
        }
        Map<String, BigDecimal> invoiceByPo = new LinkedHashMap<String, BigDecimal>();
        for (InvoiceRecord record : invoices) {
            BigDecimal sum = invoiceByPo.get(record.getPoNo());
            invoiceByPo.put(record.getPoNo(), sum == null ? record.getAmount()
                    : sum.add(record.getAmount()));
        }

        Set<String> allPos = new LinkedHashSet<String>();
        allPos.addAll(grnByPo.keySet());
        allPos.addAll(invoiceByPo.keySet());

        ReconciliationReport report = new ReconciliationReport(supplier, period);
        for (String poNo : allPos) {
            BigDecimal grn = grnByPo.get(poNo);
            BigDecimal inv = invoiceByPo.get(poNo);
            if (grn != null && inv == null) {
                report.addDiff(new DiffItem(poNo, "MISSING_INVOICE", grn, null, "有入库无发票"));
            } else if (grn == null && inv != null) {
                report.addDiff(new DiffItem(poNo, "MISSING_GRN", null, inv, "有发票无入库"));
            } else if (grn != null) {
                BigDecimal difference = grn.subtract(inv).abs();
                if (difference.compareTo(TOLERANCE) > 0) {
                    report.addDiff(new DiffItem(poNo, "AMOUNT_DIFF", grn, inv,
                            "入库与发票差额=" + grn.subtract(inv).setScale(2, RoundingMode.HALF_UP)
                                    .toPlainString()));
                }
            }
        }

        writeCsv(report);
        System.out.println("[RECONCILE] " + report.summary()
                + " -> out/diff-" + supplier + "-" + period + ".csv");
        return report;
    }

    private void writeCsv(ReconciliationReport report) {
        Path out = Paths.get("out", "diff-" + report.getSupplier() + "-"
                + report.getPeriod() + ".csv");
        try {
            Path parent = out.toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            StringBuilder sb = new StringBuilder();
            // UTF-8 BOM 便于 Excel 正确识别中文 remark
            sb.append('\uFEFF');
            sb.append("poNo,type,grnAmount,invoiceAmount,remark\n");
            for (DiffItem diff : report.getDiffs()) {
                sb.append(diff.toCsv()).append('\n');
            }
            Files.write(out, sb.toString().getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new ReconciliationException("写出对账差异文件失败: " + out.getFileName(), e);
        }
    }
}
