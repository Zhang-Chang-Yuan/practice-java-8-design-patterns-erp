package erp.facade.p1;

import java.math.BigDecimal;

/** 下单门面验收演示。Demo 只依赖门面和命令/结果模型，不直接调用子系统。 */
public class Demo {
    public static void main(String[] args) {
        // 1. 正常下单
        OrderFacade facade = new OrderFacade(0.0);
        int before = facade.availableStock("M001", "WH01");
        PlaceOrderResult ok = facade.placeOrder(
                new PlaceOrderCommand("华东机械", "M001", "WH01", 2, "SAVE50"));
        check(ok.isSuccess(), "正常下单应成功");
        check(ok.getOrderNo() != null, "成功结果应包含订单号");
        check(ok.getPayAmount().compareTo(new BigDecimal("150.00")) == 0,
                "200 减 50 应付 150.00，实际=" + ok.getPayAmount());
        int after = facade.availableStock("M001", "WH01");
        check(before == 10 && after == 8, "库存应从 10 扣到 8");
        check(facade.orderCount() == 1, "成功下单应生成 1 张订单");
        System.out.println("[PASS] 正常下单: " + ok + "，库存 " + before + "->" + after);

        // 2. 库存不足：返回失败，不生成订单
        PlaceOrderResult shortage = facade.placeOrder(
                new PlaceOrderCommand("华东机械", "M001", "WH01", 100, "SAVE50"));
        check(!shortage.isSuccess(), "库存不足应返回失败");
        check(shortage.getOrderNo() == null, "失败结果不应有订单号");
        check(facade.availableStock("M001", "WH01") == 8, "库存不足时库存不应变化");
        check(facade.orderCount() == 1, "库存不足不应生成订单");
        System.out.println("[PASS] 库存不足返回失败: " + shortage);

        // 3. 优惠券无效：锁库存后失败，必须释放库存并翻译为 PlaceOrderException
        int stockBeforeCoupon = facade.availableStock("M002", "WH01");
        try {
            facade.placeOrder(new PlaceOrderCommand("华东机械", "M002", "WH01", 2, "BAD_COUPON"));
            throw new AssertionError("无效优惠券应抛 PlaceOrderException");
        } catch (PlaceOrderException expected) {
            check(expected.getMessage().contains("BAD_COUPON"),
                    "异常消息应包含原始原因，实际=" + expected.getMessage());
            check(expected.getCause() != null, "应保留 cause");
        }
        check(facade.availableStock("M002", "WH01") == stockBeforeCoupon,
                "优惠失败后库存必须释放");
        check(facade.orderCount() == 1, "失败场景不应生成订单");
        System.out.println("[PASS] 无效优惠券异常并释放库存");

        // 4. 落单失败：释放已锁库存，Demo 打印前后库存
        OrderFacade failingFacade = new OrderFacade(1.0);
        int stockBeforeSave = failingFacade.availableStock("M001", "WH01");
        try {
            failingFacade.placeOrder(
                    new PlaceOrderCommand("华南电子", "M001", "WH01", 3, null));
            throw new AssertionError("落单失败应抛 PlaceOrderException");
        } catch (PlaceOrderException expected) {
            check(expected.getMessage().contains("落单失败"),
                    "异常消息应包含落单失败原因: " + expected.getMessage());
            check(expected.getCause() != null, "应保留原始子系统异常");
        }
        int stockAfterSave = failingFacade.availableStock("M001", "WH01");
        check(stockBeforeSave == 10 && stockAfterSave == 10,
                "落单失败后库存应释放回 10，实际=" + stockAfterSave);
        check(failingFacade.orderCount() == 0, "落单失败不应生成订单");
        System.out.println("[PASS] 落单失败库存对比: " + stockBeforeSave + "->" + stockAfterSave);

        System.out.println("[PASS] 10-1 下单门面全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
