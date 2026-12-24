package erp.adapter.p1;

import java.math.BigDecimal;

/** 老旧库存接口适配验收演示。 */
public class Demo {
    public static void main(String[] args) {
        // 业务层只面向 StockService，不直接依赖老 SDK
        StockService stock = new LegacyStockAdapter();

        check(stock.available("M001", "WH01").compareTo(new BigDecimal("10")) == 0,
                "初始库存应为 10");
        check(stock.deduct("M001", new BigDecimal("3"), "WH01"), "扣减 3 应成功");
        check(stock.available("M001", "WH01").compareTo(new BigDecimal("7")) == 0,
                "扣减后库存应为 7");

        try {
            stock.deduct("M001", new BigDecimal("1.5"), "WH01");
            throw new AssertionError("小数数量应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("1.5"), "异常应带原始值 1.5");
        }

        try {
            stock.deduct("M002", new BigDecimal("100"), "WH01");
            throw new AssertionError("库存不足应抛 StockShortageException");
        } catch (StockShortageException expected) {
            check(expected.getMessage().contains("M002")
                    && expected.getMessage().contains("WH01"),
                    "库存不足消息应包含物料与仓库");
        }

        try {
            stock.available("NO_SUCH_ITEM", "WH01");
            throw new AssertionError("老接口异常应被包装为业务异常");
        } catch (StockDeductException expected) {
            check(expected.getCause() instanceof LegacyException,
                    "业务异常 cause 应为 LegacyException");
            System.out.println("[PASS] LegacyException 已包装为 StockDeductException: "
                    + expected.getMessage());
        }

        System.out.println("[PASS] 06-1 老旧库存接口适配全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
