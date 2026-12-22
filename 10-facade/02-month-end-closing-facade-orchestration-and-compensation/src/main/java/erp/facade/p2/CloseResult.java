package erp.facade.p2;

import java.util.*;

/**
 * 月结结果
 */
public class CloseResult {
    private final List<String> succeeded = new ArrayList<String>();
    private final List<String> compensated = new ArrayList<String>();
    private String failedStep;
    private String message;
    private long costMs;

    public void addSucceeded(String step) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void addCompensated(String step) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void fail(String step, String message) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isSuccess() {
        // TODO: failedStep == null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 打印成功/补偿/失败步骤
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
