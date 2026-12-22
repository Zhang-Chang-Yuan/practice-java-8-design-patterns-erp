package erp.mediator.p2;

import java.util.*;

/**
 * MES（扣线边库存）
 */
public class MesSystem extends SubSystem {
    private final Set<String> onlineItems = new HashSet<String>();

    public MesSystem(ShipmentMediator mediator) {
        super(mediator, "MES");
        // TODO: 只上线 M001
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean handle(ShipmentOrder order) {
        // TODO: 物料未上线返回 false
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void rollback(ShipmentOrder order) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
