package erp.bridge.p2;

/** 审批待办通知。 */
public class ApprovalTodoNotification extends Notification {
    private final String approver;

    public ApprovalTodoNotification(String bizNo, String approver) {
        super(bizNo);
        if (approver == null || approver.trim().isEmpty()) {
            throw new IllegalArgumentException("approver 不能为空");
        }
        this.approver = approver.trim();
    }

    protected String subject() {
        return "审批待办";
    }

    protected String body() {
        return "单据 " + getBizNo() + " 等待审批人 " + approver + " 处理";
    }

    public int priority() {
        return 1;
    }
}
