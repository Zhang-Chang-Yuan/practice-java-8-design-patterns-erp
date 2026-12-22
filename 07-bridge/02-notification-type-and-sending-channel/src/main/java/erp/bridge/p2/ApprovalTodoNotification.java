package erp.bridge.p2;

/**
 * 审批待办通知
 */
public class ApprovalTodoNotification extends Notification {
    public ApprovalTodoNotification(String bizNo, String approver) {
        super(bizNo);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected String subject() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected String body() {
        // TODO: 含单号与审批人
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int priority() {
        // TODO: 返回 1（最高）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
