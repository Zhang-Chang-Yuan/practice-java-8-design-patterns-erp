package erp.facade.p3;

import java.util.*;
import java.time.*;
import java.nio.file.*;

/**
 * 发票数据源（子系统）
 */
public class InvoiceClient {
    private final Path file = Paths.get("data/invoice.csv");

    public List<InvoiceRecord> load(String supplier, YearMonth period) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
