package erp.proxy.p1;

import java.math.BigDecimal;

/** 成本查询权限代理验收演示。 */
public class Demo {
    public static void main(String[] args) {
        // 组合根负责注入真实实现；业务方法只依赖 CostService 接口
        CostService real = new CostServiceImpl();

        UserContext accountant = new UserContext("acc001", "COST_ACCOUNTANT");
        UserContext salesman = new UserContext("sales001", "SALESMAN");

        CostService accountantService = new CostServiceSecurityProxy(real, accountant);
        CostService salesmanService = new CostServiceSecurityProxy(real, salesman);

        BigDecimal cost = accountantService.queryCost("M001");
        BigDecimal margin = accountantService.queryMargin("M001");
        check(cost.compareTo(new BigDecimal("120.00")) == 0, "成本会计查询成本应为 120.00");
        check(margin.compareTo(new BigDecimal("0.3333")) == 0,
                "成本会计查询毛利率应为 0.3333，实际=" + margin);
        System.out.println("[PASS] 成本会计可查成本=" + cost + "，毛利率=" + margin);

        // 普通业务员查成本：拒绝，消息含 userId 与缺失角色
        try {
            salesmanService.queryCost("M001");
            throw new AssertionError("普通业务员查成本应抛 AccessDeniedException");
        } catch (AccessDeniedException expected) {
            check(expected.getMessage().contains("sales001")
                            && expected.getMessage().contains("COST_ACCOUNTANT"),
                    "拒绝消息应包含 userId 与缺少的角色: " + expected.getMessage());
            System.out.println("[PASS] 业务员查成本被拒: " + expected.getMessage());
        }

        // 未审批业务员查毛利被拒
        try {
            salesmanService.queryMargin("M001");
            throw new AssertionError("未审批业务员查毛利应被拒");
        } catch (AccessDeniedException expected) {
            check(expected.getMessage().contains("sales001"), "拒绝消息应包含 userId");
            System.out.println("[PASS] 未审批业务员查毛利被拒");
        }

        // 审批后可查
        salesman.setMarginApproved(true);
        BigDecimal approvedMargin = salesmanService.queryMargin("M001");
        check(approvedMargin.compareTo(new BigDecimal("0.3333")) == 0,
                "审批后业务员应能查询毛利");
        System.out.println("[PASS] 审批后业务员可查毛利率=" + approvedMargin);

        // 非法物料：真实实现的异常正常穿透代理
        try {
            accountantService.queryCost("NO_SUCH");
            throw new AssertionError("未知物料应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("NO_SUCH"), "异常应包含物料编码");
        }
        try {
            new CostServiceSecurityProxy(null, accountant);
            throw new AssertionError("null target 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new CostServiceSecurityProxy(real, null);
            throw new AssertionError("null user 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 12-1 成本查询权限代理全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
