package erp.facade.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 月结结果：成功步骤、失败步骤、补偿结果与总耗时。 */
public class CloseResult {
    private final List<String> succeeded = new ArrayList<String>();
    private final List<String> compensated = new ArrayList<String>();
    private final List<String> compensationFailures = new ArrayList<String>();
    private String failedStep;
    private String message;
    private long costMs;

    public void addSucceeded(String step) {
        if (step != null) {
            succeeded.add(step);
        }
    }

    public void addCompensated(String step) {
        if (step != null) {
            compensated.add(step);
        }
    }

    public void addCompensationFailure(String step, String reason) {
        compensationFailures.add((step == null ? "unknown" : step) + ": " + reason);
    }

    public void fail(String step, String message) {
        this.failedStep = step;
        this.message = message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCostMs(long costMs) {
        this.costMs = costMs;
    }

    public boolean isSuccess() {
        return failedStep == null;
    }

    public String getFailedStep() { return failedStep; }
    public String getMessage() { return message; }
    public long getCostMs() { return costMs; }
    public List<String> getSucceeded() { return Collections.unmodifiableList(succeeded); }
    public List<String> getCompensated() { return Collections.unmodifiableList(compensated); }
    public List<String> getCompensationFailures() {
        return Collections.unmodifiableList(compensationFailures);
    }

    @Override
    public String toString() {
        return "CloseResult{success=" + isSuccess()
                + ", failedStep='" + failedStep + "'"
                + ", message='" + message + "'"
                + ", costMs=" + costMs
                + ", succeeded=" + succeeded
                + ", compensated=" + compensated
                + ", compensationFailures=" + compensationFailures + "}";
    }
}
