package erp.mediator.p3;

/**
 * 会签（全通过才通过）
 */
public class CountersignMediator extends AbstractApprovalMediator {
    private String state = "PENDING";

    public CountersignMediator(long deadline) {
        super(deadline);
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void receive(Participant p, boolean approve, String comment) {
        // TODO: 任一拒绝 -> REJECTED；全部通过 -> APPROVED
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String state() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
