package erp.template.p3;

import java.time.*;
import java.io.*;

/**
 * 对账模板
 */
public abstract class AbstractReconciler {
    public final ReconciliationReport run(String supplier, YearMonth period) {
        // TODO: 五步 + finally 写审计日志 + 异常包装成报告里的差异说明
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 匹配（粒度差异点） */
    protected abstract void match(ReconciliationReport report);

    protected void load(String supplier, YearMonth period) {
        // TODO: 钩子：默认打印'加载数据'，子类可覆盖
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void analyze(ReconciliationReport report) {
        // TODO: 钩子：默认按单号排序
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected boolean generateDiffFile() {
        // TODO: 钩子：是否生成差异单文件，默认 true
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected boolean needNotify() {
        // TODO: 钩子：是否通知，默认 true
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void onDiffFound(ReconciliationReport report) {
        // TODO: 钩子：发现差异时的额外动作，默认打印条数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
