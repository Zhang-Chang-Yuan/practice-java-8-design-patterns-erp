package erp.mediator.p1;

/** 中介者接口：同事只依赖此接口，不互相引用。 */
public interface OrderMediator {
    void notify(Colleague sender, String event, Object data);
}
