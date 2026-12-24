package erp.mediator.p2;

/** 子系统基类：只认识中介者，不引用其它子系统。 */
public abstract class SubSystem {
    protected final ShipmentMediator mediator;
    protected final String name;
    protected String lastError = "";

    protected SubSystem(ShipmentMediator mediator, String name) {
        if (mediator == null) {
            throw new IllegalArgumentException("mediator 不能为空");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        this.mediator = mediator;
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public String getLastError() {
        return lastError;
    }

    public abstract boolean handle(ShipmentOrder order);

    public void rollback(ShipmentOrder order) {
        System.out.println("[" + name + "] 默认回滚: " + order.getOrderNo());
    }
}
