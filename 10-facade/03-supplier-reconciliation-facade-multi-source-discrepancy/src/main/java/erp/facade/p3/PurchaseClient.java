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

/** 采购入库数据源（子系统）。 */
public class PurchaseClient {
    private final Path file;

    public PurchaseClient() {
        this(Paths.get("data/purchase.csv"));
    }

    public PurchaseClient(Path file) {
        if (file == null) {
            throw new IllegalArgumentException("file 不能为空");
        }
        this.file = file;
    }

    public List<PurchaseRecord> load(String supplier, YearMonth period) {
        if (supplier == null || period == null) {
            throw new IllegalArgumentException("supplier/period 不能为空");
        }
        List<PurchaseRecord> result = new ArrayList<PurchaseRecord>();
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
                if (cols.length != 4) {
                    throw new IllegalArgumentException("采购入库第 " + lineNo
                            + " 行应有 4 列，实际 " + cols.length + " 列");
                }
                String rowSupplier = cols[0].trim();
                String poNo = cols[1].trim();
                BigDecimal amount = new BigDecimal(cols[2].trim());
                LocalDate date = LocalDate.parse(cols[3].trim());
                if (supplier.equals(rowSupplier) && YearMonth.from(date).equals(period)) {
                    result.add(new PurchaseRecord(rowSupplier, poNo, amount, date));
                }
            }
        } catch (IOException e) {
            throw new ReconciliationException("读取采购入库文件失败: " + fileName(), e);
        } catch (ReconciliationException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new ReconciliationException("解析采购入库文件失败: " + fileName()
                    + " 第 " + lineNo + " 行: " + e.getMessage(), e);
        }
        return result;
    }

    private String fileName() {
        return file.getFileName() == null ? file.toString() : file.getFileName().toString();
    }
}
