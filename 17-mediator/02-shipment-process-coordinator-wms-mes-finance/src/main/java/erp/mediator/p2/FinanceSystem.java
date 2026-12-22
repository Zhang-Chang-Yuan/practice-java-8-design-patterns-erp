package erp.mediator.p2;

/**
 * 财务（生成应收）
 */
public class FinanceSystem extends SubSystem {
    public FinanceSystem(ShipmentMediator mediator) {
        super(mediator, "财务");
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean handle(ShipmentOrder order) {
        // TODO: 打印生成应收单并返回 true
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void rollback(ShipmentOrder order) {
        // TODO: 打印冲销
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
