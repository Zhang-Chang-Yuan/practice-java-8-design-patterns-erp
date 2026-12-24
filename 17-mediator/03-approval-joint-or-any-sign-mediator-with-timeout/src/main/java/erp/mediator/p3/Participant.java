package erp.mediator.p3;

/** 审批参与者：只认识中介者，不认识其他参与者。 */
public class Participant {
    private final String id;
    private final String name;
    private int decision = Decision.PENDING;
    private String comment = "";

    public Participant(String id, String name) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("id 不能为空");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        this.id = id.trim();
        this.name = name.trim();
    }

    public void request(ApprovalMediator mediator) {
        if (mediator == null) {
            throw new IllegalArgumentException("mediator 不能为空");
        }
        mediator.join(this);
    }

    public void decide(ApprovalMediator mediator, boolean approve, String comment) {
        if (mediator == null) {
            throw new IllegalArgumentException("mediator 不能为空");
        }
        if (decision != Decision.PENDING) {
            throw new IllegalStateException("参与者已决策或已超时: " + name
                    + " -> " + Decision.nameOf(decision));
        }
        this.decision = approve ? Decision.APPROVED : Decision.REJECTED;
        this.comment = comment == null ? "" : comment.trim();
        mediator.receive(this, approve, this.comment);
    }

    public void markTimeout() {
        if (decision == Decision.PENDING) {
            decision = Decision.TIMEOUT;
            comment = "超时未决策";
        }
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getDecision() { return decision; }
    public String getComment() { return comment; }
}
