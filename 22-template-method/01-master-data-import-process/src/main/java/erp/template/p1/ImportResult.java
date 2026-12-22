package erp.template.p1;

import java.util.*;

/**
 * 导入结果
 */
public class ImportResult {
    private int success;
    private int failed;
    private final List<String> errors = new ArrayList<String>();
    private String failedStep;
    private long costMs;

    public void incSuccess() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void addError(int lineNo, String reason) {
        // TODO: failed++
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setFailedStep(String step) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setCostMs(long ms) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 成功/失败/错误明细/耗时
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
