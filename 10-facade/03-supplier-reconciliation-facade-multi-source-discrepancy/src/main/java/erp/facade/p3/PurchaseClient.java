package erp.facade.p3;

import java.util.*;
import java.time.*;
import java.nio.file.*;

/**
 * 采购入库数据源（子系统）
 */
public class PurchaseClient {
    private final Path file = Paths.get("data/purchase.csv");

    public List<PurchaseRecord> load(String supplier, YearMonth period) {
        // TODO: 读 CSV 并按供应商/账期过滤；IO 异常包成 ReconciliationException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
