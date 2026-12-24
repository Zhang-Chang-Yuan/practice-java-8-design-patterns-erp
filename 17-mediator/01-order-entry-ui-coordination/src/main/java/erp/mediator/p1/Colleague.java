package erp.mediator.p1;

/** 同事基类。 */
public abstract class Colleague {
    protected final OrderMediator mediator;
    protected final String name;

    protected Colleague(OrderMediator mediator, String name) {
        if (mediator == null) {
            throw new IllegalArgumentException("mediator 不能为空");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        this.mediator = mediator;
        this.name = name.trim();
    }

    public void changed(String event, Object data) {
        if (event == null || event.trim().isEmpty()) {
            throw new IllegalArgumentException("event 不能为空");
        }
        mediator.notify(this, event, data);
    }

    public String getName() {
        return name;
    }
}
