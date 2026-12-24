package erp.facade.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** 发票数据源（子系统）。 */
public class InvoiceClient {
    private final Path file;

    public InvoiceClient() {
        this(Paths.get("data/invoice.csv"));
    }

    public InvoiceClient(Path file) {
        if (file == null) {
            throw new IllegalArgumentException("file 不能为空");
        }
        this.file = file;
    }

    public List<InvoiceRecord> load(String supplier, YearMonth period) {
        if (supplier == null || period == null) {
            throw new IllegalArgumentException("supplier/period 不能为空");
        }
        List<InvoiceRecord> result = new ArrayList<InvoiceRecord>();
        int lineNo = 0;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            boolean firstDataCheck = true;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                if (firstDataCheck && trimmed.toLowerCase(Locale.ROOT).startsWith("supplier,")) {
                    firstDataCheck = false;
                    continue;
                }
                firstDataCheck = false;
                String[] cols = line.split(",", -1);
                if (cols.length != 5) {
                    throw new IllegalArgumentException("发票文件第 " + lineNo
                            + " 行应有 5 列，实际 " + cols.length + " 列");
                }
                String rowSupplier = cols[0].trim();
                String poNo = cols[1].trim();
                String invoiceNo = cols[2].trim();
                BigDecimal amount = new BigDecimal(cols[3].trim());
                LocalDate date = LocalDate.parse(cols[4].trim());
                if (supplier.equals(rowSupplier) && YearMonth.from(date).equals(period)) {
                    result.add(new InvoiceRecord(rowSupplier, poNo, invoiceNo, amount, date));
                }
            }
        } catch (IOException e) {
            throw new ReconciliationException("读取发票文件失败: " + fileName(), e);
        } catch (ReconciliationException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new ReconciliationException("解析发票文件失败: " + fileName()
                    + " 第 " + lineNo + " 行: " + e.getMessage(), e);
        }
        return result;
    }

    private String fileName() {
        return file.getFileName() == null ? file.toString() : file.getFileName().toString();
    }
}
