package erp.state.p1;

import java.util.Set;

/** 订单状态机验收演示。 */
public class Demo {
    public static void main(String[] args) {
        Order order = new Order("SO1001");
        check("待付款".equals(order.getState().name()), "初始状态应为待付款");
        check(order.getState().allowedActions().contains("pay")
                        && order.getState().allowedActions().contains("cancel")
                        && !order.getState().allowedActions().contains("ship"),
                "待付款允许动作应只有 pay/cancel，实际="
                        + order.getState().allowedActions());
        System.out.println("待付款 allowedActions=" + order.getState().allowedActions());

        order.pay();
        check("已付款".equals(order.getState().name()), "付款后应为已付款");
        check(order.getState().allowedActions().contains("ship")
                        && order.getState().allowedActions().contains("cancel"),
                "已付款允许动作应为 ship/cancel");
        System.out.println("已付款 allowedActions=" + order.getState().allowedActions());

        order.ship();
        check("已发货".equals(order.getState().name()), "发货后应为已发货");
        check(order.getState().allowedActions().contains("complete")
                        && !order.getState().allowedActions().contains("cancel"),
                "已发货允许动作应只有 complete");
        System.out.println("已发货 allowedActions=" + order.getState().allowedActions());

        // 非法操作 1：已发货取消
        try {
            order.cancel();
            throw new AssertionError("已发货订单取消应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("已发货")
                            && expected.getMessage().contains("cancel")
                            && expected.getMessage().contains("complete"),
                    "异常消息应含当前状态/操作/允许动作: " + expected.getMessage());
            System.out.println("[捕获] " + expected.getMessage());
        }

        order.complete();
        check("已完成".equals(order.getState().name()), "完成后应为已完成");
        check(order.getState().allowedActions().isEmpty(), "已完成不应有允许动作");
        System.out.println("已完成 allowedActions=" + order.getState().allowedActions());

        // 非法操作 2：已完成付款
        try {
            order.pay();
            throw new AssertionError("已完成订单付款应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("已完成")
                            && expected.getMessage().contains("pay"),
                    "异常消息应含当前状态与操作: " + expected.getMessage());
            System.out.println("[捕获] " + expected.getMessage());
        }

        // 已付款可以取消，且打印退款提示
        Order paidOrder = new Order("SO1002");
        paidOrder.pay();
        paidOrder.cancel();
        check("已取消".equals(paidOrder.getState().name()), "已付款取消后应为已取消");
        check(paidOrder.getState().allowedActions().isEmpty(), "已取消为终态");
        System.out.println("[PASS] 已付款取消走退款提示并进入终态");

        try {
            new Order(" ");
            throw new AssertionError("空订单号应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 20-1 订单状态机全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
