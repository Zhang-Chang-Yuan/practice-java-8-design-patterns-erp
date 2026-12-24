package erp.builder.p1;

import java.math.BigDecimal;
import java.time.LocalDate;

/** 采购订单构建器验收演示。 */
public class Demo {
    public static void main(String[] args) {
        testNormalAndDefaults();
        testTwoBuildsIndependent();
        testValidationAndExceptions();
        System.out.println("[PASS] 04-1 采购订单构建器全部验收项通过");
    }

    private static void testNormalAndDefaults() {
        LocalDate orderDate = LocalDate.of(2026, 12, 21);
        PurchaseOrder order = new PurchaseOrderBuilder()
                .orderNo("PO20261221001")
                .supplier("华东机械")
                .orderDate(orderDate)
                .addLine("M001", "0.1", "0.2")
                .addLine("M002", "0.2", "0.1")
                .addLine("M003", "2", "12.50")
                .deliveryAddress("广州市天河区")
                .remark("月结采购")
                .approver("张经理")
                .build();
        System.out.println(order);

        check("CNY".equals(order.getCurrency()), "currency 默认应为 CNY");
        check("NET30".equals(order.getPaymentTerm()), "paymentTerm 默认应为 NET30");
        check(orderDate.plusDays(7).equals(order.getDeliveryDate()), "deliveryDate 默认应为下单日+7天");
        check(order.getTotalAmount().compareTo(new BigDecimal("25.04")) == 0,
                "三行金额汇总应为 25.04，实际=" + order.getTotalAmount());
        try {
            order.getLines().add(new PurchaseOrderLine("HACK", BigDecimal.ONE, BigDecimal.ONE));
            throw new AssertionError("getLines() 应返回不可修改列表");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        System.out.println("[PASS] 默认值、金额汇总与 getLines 只读");
    }

    private static void testTwoBuildsIndependent() {
        PurchaseOrderBuilder builder = new PurchaseOrderBuilder()
                .orderNo("PO20261221002")
                .supplier("华南电子")
                .addLine("M010", "1", "10.00");
        PurchaseOrder first = builder.build();
        builder.addLine("M011", "2", "5.00");
        PurchaseOrder second = builder.build();

        check(first != second, "两次 build 应产生不同订单对象");
        check(first.getLines().size() == 1, "第一次构建后追加明细不应影响已有订单");
        check(first.getTotalAmount().compareTo(new BigDecimal("10.00")) == 0,
                "第一次订单总额不应变化");
        check(second.getLines().size() == 2
                        && second.getTotalAmount().compareTo(new BigDecimal("20.00")) == 0,
                "第二次订单应包含新增明细");
        System.out.println("[PASS] 同一 builder 两次 build 结果互相独立");
    }

    private static void testValidationAndExceptions() {
        try {
            new PurchaseOrderBuilder().orderNo("PO-X").addLine("M1", "1", "1").build();
            throw new AssertionError("缺供应商应失败");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("supplier"), "缺供应商异常应含 supplier");
        }

        try {
            new PurchaseOrderBuilder().orderNo("PO-X").supplier("S").build();
            throw new AssertionError("空明细应失败");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("lines"), "空明细异常应含 lines");
        }

        try {
            new PurchaseOrderBuilder().addLine("M1", "not-a-number", "1");
            throw new AssertionError("非法 qty 应失败");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("qty"), "非法数字异常应含字段名 qty");
        }

        try {
            new PurchaseOrderBuilder().orderNo("PO-X").supplier("S")
                    .addLine("M1", "0", "1").build();
            throw new AssertionError("qty=0 应校验失败");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("qty"), "qty 校验异常应含字段名");
        }
        System.out.println("[PASS] build 校验与数组/数字异常分支");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
