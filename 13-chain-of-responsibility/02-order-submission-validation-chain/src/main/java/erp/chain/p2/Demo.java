package erp.chain.p2;

import java.math.BigDecimal;

/** 订单提交校验链验收演示。 */
public class Demo {
    public static void main(String[] args) {
        ValidatorChain chain = new ValidatorChain()
                .add(new RequiredFieldValidator())
                .add(new QtyLimitValidator())
                .add(new CreditLimitValidator());

        // 客户为空 + 数量 0 + 超信用额度
        OrderContext bad = new OrderContext();
        bad.setCustomer(null);
        bad.setItem("M001");
        bad.setWarehouse("WH01");
        bad.setQty(0);
        bad.setAmount(new BigDecimal("20000.00"));
        bad.setCreditUsed(new BigDecimal("45000.00"));
        bad.setCreditLimit(new BigDecimal("50000.00"));

        ValidationResult fast = chain.validate(bad, true);
        check(!fast.isValid(), "非法订单应校验失败");
        check(fast.getErrors().size() == 1, "failFast=true 应只返回 1 条错误，实际="
                + fast.getErrors());
        check(fast.getErrors().get(0).contains("customer"),
                "failFast 首条错误应来自 RequiredFieldValidator");
        System.out.println("[FAIL-FAST] " + fast);

        ValidationResult all = chain.validate(bad, false);
        check(!all.isValid(), "非法订单应校验失败");
        check(all.getErrors().size() == 3, "failFast=false 应返回 3 条错误，实际="
                + all.getErrors());
        check(all.getErrors().get(0).contains("customer")
                        && all.getErrors().get(1).contains("qty")
                        && all.getErrors().get(2).contains("信用额度"),
                "错误顺序应与链顺序一致: " + all.getErrors());
        System.out.println("[COLLECT-ALL] " + all);

        try {
            all.getErrors().add("HACK");
            throw new AssertionError("getErrors() 应返回不可修改列表");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }

        // 全部通过
        OrderContext good = new OrderContext();
        good.setCustomer("华东机械");
        good.setItem("M001");
        good.setWarehouse("WH01");
        good.setQty(2);
        good.setAmount(new BigDecimal("1000.00"));
        good.setCreditUsed(new BigDecimal("1000.00"));
        good.setCreditLimit(new BigDecimal("5000.00"));
        ValidationResult valid = chain.validate(good, false);
        check(valid.isValid() && valid.getErrors().isEmpty(), "合法订单应通过校验");
        System.out.println("[VALID] " + valid);

        // 边界：数量 1 与 9999 合法；0 与 10000 非法
        good.setQty(9999);
        check(chain.validate(good, false).isValid(), "qty=9999 应合法");
        good.setQty(10000);
        check(!chain.validate(good, false).isValid(), "qty=10000 应非法");

        // null ctx 也不抛异常，错误进入结果
        ValidationResult nullCtx = chain.validate(null, false);
        check(!nullCtx.isValid() && nullCtx.getErrors().size() == 1,
                "null 上下文应返回错误而不是抛异常");
        System.out.println("[PASS] 13-2 订单提交校验链全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
