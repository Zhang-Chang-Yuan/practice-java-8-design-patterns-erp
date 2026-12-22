package erp.mediator.p1;

/**
 * 中介者接口
 */
public interface OrderMediator {
    /** TODO: 同事状态变化时通知中介者 */
    void notify(Colleague sender, String event, Object data);
}
