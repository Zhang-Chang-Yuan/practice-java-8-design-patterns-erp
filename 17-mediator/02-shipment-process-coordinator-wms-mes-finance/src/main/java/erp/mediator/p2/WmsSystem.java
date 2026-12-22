package erp.mediator.p2;

import java.util.*;

/**
 * WMS（拣货出库）
 */
public class WmsSystem extends SubSystem {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();

    public WmsSystem(ShipmentMediator mediator) {
        super(mediator, "WMS");
        // TODO: 初始化 M001=5
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean handle(ShipmentOrder order) {
        // TODO: 库存不足返回 false
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void rollback(ShipmentOrder order) {
        // TODO: 库存加回去
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
