package erp.mediator.p3;

/** 会签：所有人通过才 APPROVED，任一拒绝立即 REJECTED。 */
public class CountersignMediator extends AbstractApprovalMediator {
    private String state = "PENDING";

    public CountersignMediator(long deadline) {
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
        if (!approve) {
            state = "REJECTED";
            log("会签结果: REJECTED（" + p.getName() + " 拒绝）");
            return;
        }
        boolean allApproved = true;
        for (Participant participant : participants) {
            int decision = participant == p
                    ? Decision.APPROVED : participant.getDecision();
            if (decision != Decision.APPROVED) {
                allApproved = false;
                break;
            }
        }
        if (allApproved) {
            state = "APPROVED";
            log("会签结果: APPROVED（全部通过）");
        }
    }

    public String state() {
        return state;
    }

    protected void evaluateTimeout(long nowMillis) {
        state = "REJECTED";
        log(nowMillis, "会签结果: REJECTED（存在超时未决参与者）");
    }
}
