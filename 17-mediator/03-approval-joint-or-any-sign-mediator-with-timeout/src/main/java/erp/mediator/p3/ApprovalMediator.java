package erp.mediator.p3;

import java.util.*;

/**
 * 审批中介者
 */
public interface ApprovalMediator {
    /** TODO: 登记参与者 */
    void join(Participant p);

    /** TODO: 接收决策 */
    void receive(Participant p, boolean approve, String comment);

    /** TODO: PENDING / APPROVED / REJECTED */
    String state();

    /** TODO: 超时处理 */
    void timeout(long nowMillis);

    /** TODO: 审批轨迹 */
    List<String> trail();
}
