package erp.mediator.p2;

import java.util.ArrayList;
import java.util.List;

/** 出库协调者（具体中介者）：负责子系统编排与失败逆序回滚。 */
public class ShipmentCoordinator implements ShipmentMediator {
    private final List<SubSystem> systems = new ArrayList<SubSystem>();

    public void register(SubSystem system) {
        if (system == null) {
            throw new IllegalArgumentException("system 不能为空");
        }
        systems.add(system);
    }

    public ShipmentResult ship(ShipmentOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("order 不能为空");
        }
        List<String> steps = new ArrayList<String>();
        List<SubSystem> succeeded = new ArrayList<SubSystem>();
        for (SubSystem system : systems) {
            boolean ok;
            String reason;
            try {
                ok = system.handle(order);
                reason = system.getLastError();
            } catch (RuntimeException e) {
                ok = false;
                reason = e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
            }
            if (ok) {
                succeeded.add(system);
                steps.add(system.getName() + " 成功");
                continue;
            }
            steps.add(system.getName() + " 失败: " + reason);
            ShipmentResult failed = new ShipmentResult(false,
                    system.getName() + " 处理失败，已逆序回滚 " + succeeded.size()
                            + " 个已成功子系统: " + reason);
            for (String step : steps) {
                failed.addStep(step);
            }
            for (int i = succeeded.size() - 1; i >= 0; i--) {
                SubSystem previous = succeeded.get(i);
                previous.rollback(order);
                failed.addStep(previous.getName() + " 回滚");
            }
            return failed;
        }
        ShipmentResult result = new ShipmentResult(true,
                "出库成功，共执行 " + steps.size() + " 个步骤");
        for (String step : steps) {
            result.addStep(step);
        }
        return result;
    }
}
