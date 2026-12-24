package erp.chain.p1;

import java.math.BigDecimal;

/** 采购申请分级审批验收演示。 */
public class Demo {
    public static void main(String[] args) {
        SupervisorApprover supervisor = new SupervisorApprover();
        ManagerApprover manager = new ManagerApprover();
        DirectorApprover director = new DirectorApprover();
        supervisor.setNext(manager).setNext(director);

        ApprovalResult r500 = supervisor.approve(
                new PurchaseRequest("PR-500", new BigDecimal("500"), "张三"));
        check(r500.isApproved() && "主管".equals(r500.getApprover()),
                "500 应由主管审批");
        check(r500.getPath().size() == 1 && "主管".equals(r500.getPath().get(0)),
                "500 路径应只有主管");
        System.out.println("[500] " + r500);

        ApprovalResult r8000 = supervisor.approve(
                new PurchaseRequest("PR-8000", new BigDecimal("8000"), "李四"));
        check(r8000.isApproved() && "经理".equals(r8000.getApprover()),
                "8000 应由经理审批");
        check(r8000.getPath().toString().equals("[主管, 经理]"),
                "8000 路径应为 [主管, 经理]");
        System.out.println("[8000] " + r8000);

        ApprovalResult r80000 = supervisor.approve(
                new PurchaseRequest("PR-80000", new BigDecimal("80000"), "王五"));
        check(r80000.isApproved() && "总监".equals(r80000.getApprover()),
                "80000 应由总监审批");
        check(r80000.getPath().toString().equals("[主管, 经理, 总监]"),
                "80000 路径应为 主管→经理→总监，实际=" + r80000.getPath());
        System.out.println("[80000] " + r80000);

        ApprovalResult r500000 = supervisor.approve(
                new PurchaseRequest("PR-500000", new BigDecimal("500000"), "赵六"));
        check(!r500000.isApproved() && r500000.getApprover() == null,
                "500000 无匹配审批人应返回失败");
        check(r500000.getMessage().contains("无人可审"), "失败消息应说明无人可审");
        check(r500000.getPath().toString().equals("[主管, 经理, 总监]"),
                "无人可审时 path 仍应记录经过的节点");
        System.out.println("[500000] " + r500000);

        // 扩展：只在链尾挂一个新节点，不修改任何已有审批人类
        director.setNext(new VpApprover());
        ApprovalResult rExtended = supervisor.approve(
                new PurchaseRequest("PR-500000-VP", new BigDecimal("500000"), "赵六"));
        check(rExtended.isApproved() && "副总".equals(rExtended.getApprover()),
                "挂上副总后 500000 应可审批");
        System.out.println("[扩展 VP 后 500000] " + rExtended);

        try {
            new PurchaseRequest("PR-ZERO", BigDecimal.ZERO, "测试");
            throw new AssertionError("金额 0 应被拒绝");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("大于 0"), "异常应说明金额必须大于 0");
        }
        try {
            new PurchaseRequest("PR-NEG", new BigDecimal("-1"), "测试");
            throw new AssertionError("负数金额应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 13-1 采购申请分级审批全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
