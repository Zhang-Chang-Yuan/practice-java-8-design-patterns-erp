package erp.mediator.p3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 审批中介者基类：登记、轨迹、超时标记等公共逻辑。 */
public abstract class AbstractApprovalMediator implements ApprovalMediator {
    protected final List<Participant> participants = new ArrayList<Participant>();
    protected final List<String> trail = new ArrayList<String>();
    protected final long deadline;

    protected AbstractApprovalMediator(long deadline) {
        this.deadline = deadline;
    }

    public void join(Participant p) {
        if (p == null) {
            throw new IllegalArgumentException("Participant 不能为空");
        }
        for (Participant existing : participants) {
            if (existing.getId().equals(p.getId())) {
                throw new IllegalArgumentException("参与者重复加入: " + p.getId());
            }
        }
        participants.add(p);
        log("加入: " + p.getName() + "(" + p.getId() + ")");
    }

    public void timeout(long nowMillis) {
        if (nowMillis <= deadline) {
            log(nowMillis, "未超过 deadline=" + deadline + "，暂不触发超时");
            return;
        }
        if (!"PENDING".equals(state())) {
            log(nowMillis, "审批已结束(" + state() + ")，忽略超时");
            return;
        }
        boolean markedAny = false;
        for (Participant participant : participants) {
            if (participant.getDecision() == Decision.PENDING) {
                participant.markTimeout();
                log(nowMillis, "超时: " + participant.getName()
                        + "(" + participant.getId() + ") -> TIMEOUT");
                markedAny = true;
            }
        }
        if (markedAny) {
            evaluateTimeout(nowMillis);
        }
    }

    /** 标记超时后由子类按会签/或签规则冻结最终结果。 */
    protected abstract void evaluateTimeout(long nowMillis);

    protected void log(String msg) {
        log(System.currentTimeMillis(), msg);
    }

    protected void log(long timestamp, String msg) {
        trail.add(timestamp + "|" + msg);
    }

    protected void ensureJoined(Participant p) {
        if (p == null) {
            throw new IllegalArgumentException("Participant 不能为空");
        }
        if (!participants.contains(p)) {
            throw new IllegalArgumentException("参与者尚未登记: " + p.getId());
        }
    }

    public List<String> trail() {
        return Collections.unmodifiableList(new ArrayList<String>(trail));
    }
}
