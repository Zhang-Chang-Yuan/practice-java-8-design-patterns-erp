package erp.mediator.p3;

/**
 * 或签（一人通过即可）
 */
public class AnySignMediator extends AbstractApprovalMediator {
    private String state = "PENDING";

    public AnySignMediator(long deadline) {
        super(deadline);
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void receive(Participant p, boolean approve, String comment) {
        // TODO: 任一通过 -> APPROVED；全拒 -> REJECTED
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String state() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
