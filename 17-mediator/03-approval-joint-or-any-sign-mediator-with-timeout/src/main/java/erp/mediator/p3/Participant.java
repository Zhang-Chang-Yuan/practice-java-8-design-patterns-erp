package erp.mediator.p3;

/**
 * 审批参与者
 */
public class Participant {
    private final String id;
    private final String name;
    private int decision = Decision.PENDING;
    private String comment;

    public Participant(String id, String name) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void request(ApprovalMediator mediator) {
        // TODO: 向中介者登记自己
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void decide(ApprovalMediator mediator, boolean approve, String comment) {
        // TODO: 记录决策后交给 mediator.receive
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void markTimeout() {
        // TODO: decision = TIMEOUT
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int getDecision() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getName() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getComment() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
