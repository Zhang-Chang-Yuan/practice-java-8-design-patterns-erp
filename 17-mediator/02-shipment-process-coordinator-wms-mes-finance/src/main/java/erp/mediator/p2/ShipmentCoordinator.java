package erp.mediator.p2;

import java.util.*;

/**
 * 出库协调者（具体中介者）
 */
public class ShipmentCoordinator implements ShipmentMediator {
    private final List<SubSystem> systems = new ArrayList<SubSystem>();

    public void register(SubSystem system) {
        // TODO: 按执行顺序注册
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public ShipmentResult ship(ShipmentOrder order) {
        // TODO: 顺序调用，失败则逆序打 rollback，返回结果
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
