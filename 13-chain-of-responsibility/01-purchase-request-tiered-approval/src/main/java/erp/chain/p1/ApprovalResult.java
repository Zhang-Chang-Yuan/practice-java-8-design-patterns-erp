package erp.chain.p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 审批结果：是否通过、最终审批人、经过的路径与说明。 */
public class ApprovalResult {
    private final boolean approved;
    private final String approver;
    private final List<String> path = new ArrayList<String>();
    private final String message;

    public ApprovalResult(boolean approved, String approver, String message) {
        this.approved = approved;
        this.approver = approver;
        this.message = message == null ? "" : message;
    }

    public void addPath(String role) {
        if (role != null) {
            path.add(role);
        }
    }

    /** 转发回溯时把当前节点插到路径最前面。 */
    public void prependPath(String role) {
        if (role != null) {
            path.add(0, role);
        }
    }

    public boolean isApproved() { return approved; }
    public String getApprover() { return approver; }
    public String getMessage() { return message; }
    public List<String> getPath() { return Collections.unmodifiableList(path); }

    @Override
    public String toString() {
        return "ApprovalResult{approved=" + approved + ", approver='" + approver
                + "', path=" + path + ", message='" + message + "'}";
    }
}
