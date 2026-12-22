package erp.mediator.p1;

/**
 * 同事基类
 */
public abstract class Colleague {
    protected final OrderMediator mediator;
    protected final String name;

    protected Colleague(OrderMediator mediator, String name) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void changed(String event, Object data) {
        // TODO: 调 mediator.notify
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getName() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
