package erp.mediator.p2;

import java.math.BigDecimal;

/** 出货流程协调者验收演示。 */
public class Demo {
    public static void main(String[] args) {
        testSuccess();
        testWmsInsufficient();
        testMesFailureRollbackWms();
        testValidation();
        System.out.println("[PASS] 17-2 出货流程协调者全部验收项通过");
    }

    private static void testSuccess() {
        ShipmentCoordinator coordinator = new ShipmentCoordinator();
        WmsSystem wms = new WmsSystem(coordinator);
        MesSystem mes = new MesSystem(coordinator);
        FinanceSystem finance = new FinanceSystem(coordinator);
        coordinator.register(wms);
        coordinator.register(mes);
        coordinator.register(finance);

        ShipmentResult result = coordinator.ship(
                new ShipmentOrder("SO-OK", "M001", 3, new BigDecimal("300.00")));
        check(result.isSuccess(), "正常出库应成功");
        check(result.getSteps().size() == 3, "正常出库结果应有 3 个 step，实际=" + result.getSteps());
        check(wms.getStock("M001") == 2, "WMS 库存应扣减为 2，实际=" + wms.getStock("M001"));
        System.out.println("[正常场景] " + result);
    }

    private static void testWmsInsufficient() {
        ShipmentCoordinator coordinator = new ShipmentCoordinator();
        WmsSystem wms = new WmsSystem(coordinator);
        MesSystem mes = new MesSystem(coordinator);
        FinanceSystem finance = new FinanceSystem(coordinator);
        coordinator.register(wms);
        coordinator.register(mes);
        coordinator.register(finance);

        ShipmentResult result = coordinator.ship(
                new ShipmentOrder("SO-SHORT", "M001", 10, new BigDecimal("1000.00")));
        check(!result.isSuccess(), "WMS 库存不足应返回失败");
        check(result.getSteps().size() == 1,
                "WMS 第一步失败后不应再执行后续系统，steps=" + result.getSteps());
        check(!result.getSteps().toString().contains("MES")
                        && !result.getSteps().toString().contains("财务"),
                "后续系统不应执行");
        check(wms.getStock("M001") == 5, "失败后 WMS 库存应保持 5");
        System.out.println("[WMS 库存不足] " + result);
    }

    private static void testMesFailureRollbackWms() {
        ShipmentCoordinator coordinator = new ShipmentCoordinator();
        WmsSystem wms = new WmsSystem(coordinator);
        MesSystem mes = new MesSystem(coordinator);
        FinanceSystem finance = new FinanceSystem(coordinator);
        coordinator.register(wms);
        coordinator.register(mes);
        coordinator.register(finance);

        ShipmentResult result = coordinator.ship(
                new ShipmentOrder("SO-MES-FAIL", "M002", 1, new BigDecimal("100.00")));
        check(!result.isSuccess(), "MES 未上线应返回失败");
        check(result.getMessage().contains("MES") && result.getMessage().contains("物料未上线"),
                "失败原因应保留 MES/物料未上线: " + result.getMessage());
        check(result.getSteps().size() == 3 && result.getSteps().get(0).startsWith("WMS 成功")
                        && result.getSteps().get(1).startsWith("MES 失败")
                        && result.getSteps().get(2).startsWith("WMS 回滚"),
                "应 WMS 成功 -> MES 失败 -> WMS 回滚: " + result.getSteps());
        check(wms.getStock("M002") == 5,
                "WMS 回滚后库存应恢复为 5，实际=" + wms.getStock("M002"));
        System.out.println("[MES 未上线] " + result);
    }

    private static void testValidation() {
        ShipmentCoordinator coordinator = new ShipmentCoordinator();
        try {
            coordinator.ship(null);
            throw new AssertionError("null 订单应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new ShipmentOrder("SO-BAD", "M001", 0, BigDecimal.ONE);
            throw new AssertionError("qty<=0 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            coordinator.register(null);
            throw new AssertionError("null 子系统应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
