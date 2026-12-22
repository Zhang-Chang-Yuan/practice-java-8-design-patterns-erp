package erp.template.p3;

import java.io.*;

/**
 * 按物料对账
 */
public class ByItemReconciler extends AbstractReconciler {
    protected void match(ReconciliationReport report) {
        // TODO: 按物料汇总数量比对
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected boolean generateDiffFile() {
        // TODO: 返回 false（该供应商只要邮件）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
