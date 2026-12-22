package erp.mediator.p2;

/**
 * 子系统基类（只认识中介者）
 */
public abstract class SubSystem {
    protected final ShipmentMediator mediator;
    protected final String name;

    protected SubSystem(ShipmentMediator mediator, String name) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getName() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 处理出库单，成功返回 true */
    public abstract boolean handle(ShipmentOrder order);

    public void rollback(ShipmentOrder order) {
        // TODO: 默认打印回滚（子类按需覆盖）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
