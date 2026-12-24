package erp.template.p2;

/** 审核结果。 */
public class AuditResult {
    private boolean success = true;
    private String failedStep;
    private String message;
    private long costMs;
    private String flowNo;

    public static AuditResult ok(String flowNo) {
        AuditResult result = new AuditResult();
        result.success = true;
        result.flowNo = flowNo;
        result.message = "审核成功";
        return result;
    }

    public static AuditResult fail(String step, String message) {
        AuditResult result = new AuditResult();
        result.success = false;
        result.failedStep = step;
        result.message = message == null ? "" : message;
        return result;
    }

    public boolean isSuccess() { return success; }
    public String getFailedStep() { return failedStep; }
    public String getMessage() { return message; }
    public long getCostMs() { return costMs; }
    public String getFlowNo() { return flowNo; }

    public void setCostMs(long ms) {
        this.costMs = ms;
    }

    public void setFlowNo(String flowNo) {
        this.flowNo = flowNo;
    }

    @Override
    public String toString() {
        return "AuditResult{success=" + success + ", failedStep='" + failedStep
                + "', message='" + message + "', costMs=" + costMs
                + ", flowNo='" + flowNo + "'}";
    }
}
