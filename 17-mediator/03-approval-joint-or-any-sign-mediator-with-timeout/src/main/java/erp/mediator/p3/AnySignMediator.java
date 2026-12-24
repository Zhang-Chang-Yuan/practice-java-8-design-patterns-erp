package erp.mediator.p3;

/** 或签：任一通过立即 APPROVED，全部拒绝/超时才 REJECTED。 */
public class AnySignMediator extends AbstractApprovalMediator {
    private String state = "PENDING";

    public AnySignMediator(long deadline) {
        super(deadline);
    }

    public void receive(Participant p, boolean approve, String comment) {
        ensureJoined(p);
        if (!"PENDING".equals(state)) {
            log("审批已冻结(" + state + ")，忽略 " + p.getName() + " 的后续决策");
            return;
        }
        String opinion = comment == null || comment.trim().isEmpty() ? "" : "，意见=" + comment.trim();
        log("决策: " + p.getName() + " -> "
                + (approve ? "APPROVED" : "REJECTED") + opinion);
        if (approve) {
            state = "APPROVED";
            log("或签结果: APPROVED（" + p.getName() + " 通过）");
            return;
        }
        boolean allRejected = true;
        for (Participant participant : participants) {
            int decision = participant == p
                    ? Decision.REJECTED : participant.getDecision();
            if (decision == Decision.PENDING || decision == Decision.APPROVED) {
                allRejected = false;
                break;
            }
        }
        if (allRejected) {
            state = "REJECTED";
            log("或签结果: REJECTED（全部拒绝/超时）");
        }
    }

    public String state() {
        return state;
    }

    protected void evaluateTimeout(long nowMillis) {
        boolean anyApproved = false;
        for (Participant participant : participants) {
            if (participant.getDecision() == Decision.APPROVED) {
                anyApproved = true;
                break;
            }
        }
        if (anyApproved) {
            state = "APPROVED";
            log(nowMillis, "或签结果: APPROVED（已有通过者）");
        } else {
            state = "REJECTED";
            log(nowMillis, "或签结果: REJECTED（全部拒绝或超时）");
        }
    }
}
