package erp.mediator.p3;

import java.util.List;

/** 审批中介者。 */
public interface ApprovalMediator {
    void join(Participant p);

    void receive(Participant p, boolean approve, String comment);

    /** PENDING / APPROVED / REJECTED。 */
    String state();

    void timeout(long nowMillis);

    List<String> trail();
}
