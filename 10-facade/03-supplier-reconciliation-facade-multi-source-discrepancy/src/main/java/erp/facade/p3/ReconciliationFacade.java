package erp.facade.p3;

import java.time.*;

/**
 * 对账门面
 */
public class ReconciliationFacade {
    private final PurchaseClient purchase;
    private final InvoiceClient invoice;

    public ReconciliationFacade(PurchaseClient p, InvoiceClient i) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public ReconciliationReport reconcile(String supplierCode, YearMonth period) {
        // TODO: 加载两方数据 -> 按 poNo 分组比对 -> 生成差异 -> 落盘 -> 返回报告
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private void writeCsv(ReconciliationReport report) {
        // TODO: 写 out/diff-<supplier>-<period>.csv，目录不存在要创建
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
