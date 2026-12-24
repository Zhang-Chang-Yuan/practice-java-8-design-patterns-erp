package erp.template.p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 导入结果。 */
public class ImportResult {
    private int success;
    private int failed;
    private final List<String> errors = new ArrayList<String>();
    private String failedStep;
    private String failureMessage;
    private long costMs;

    public void incSuccess() {
        success++;
    }

    public void addError(int lineNo, String reason) {
        failed++;
        errors.add("第" + lineNo + "行: " + (reason == null ? "未知错误" : reason));
    }

    public void setFailedStep(String step) {
        this.failedStep = step;
    }

    public void setFailureMessage(String failureMessage) {
        this.failureMessage = failureMessage;
    }

    public void setCostMs(long ms) {
        this.costMs = ms;
    }

    public int getSuccess() { return success; }
    public int getFailed() { return failed; }
    public String getFailedStep() { return failedStep; }
    public String getFailureMessage() { return failureMessage; }
    public long getCostMs() { return costMs; }
    public List<String> getErrors() {
        return Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    @Override
    public String toString() {
        return "ImportResult{success=" + success + ", failed=" + failed
                + ", failedStep='" + failedStep + "', failureMessage='" + failureMessage
                + "', costMs=" + costMs + ", errors=" + errors + "}";
    }
}
