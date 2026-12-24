package erp.template.p2;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;

/** 单据审核流程模板验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        SalesOrderAuditFlow salesFlow = new SalesOrderAuditFlow();
        AuditResult sales = salesFlow.audit(
                new Document("SO-001", "SALES", new BigDecimal("1000.00"), 2));
        check(sales.isSuccess(), "销售订单审核应成功: " + sales);
        check(sales.getFlowNo() != null && sales.getFlowNo().startsWith("AP-SO-001"),
                "销售订单应产出审批流水号");
        System.out.println("[销售结果] " + sales);

        PurchaseOrderAuditFlow purchaseFlow = new PurchaseOrderAuditFlow();
        AuditResult purchase = purchaseFlow.audit(
                new Document("PO-001", "PURCHASE", new BigDecimal("500.00"), 0));
        check(!purchase.isSuccess(), "采购订单数量 0 应审核失败");
        check("计算".equals(purchase.getFailedStep()),
                "采购订单数量 0 的 failedStep 应为 计算，实际=" + purchase.getFailedStep());
        check(purchase.getMessage().contains("数量必须大于 0"),
                "失败消息应说明数量原因: " + purchase.getMessage());
        check(purchase.getFlowNo() != null, "失败审核也应可追溯审批流水号");
        System.out.println("[采购结果] " + purchase);

        PaymentAuditFlow paymentFlow = new PaymentAuditFlow();
        AuditResult payment = paymentFlow.audit(
                new Document("PAY-001", "PAYMENT", new BigDecimal("2000.00"), 1));
        check(payment.isSuccess(), "付款单审核应成功: " + payment);
        check(payment.getFlowNo() != null, "付款单应产出审批流水号");
        System.out.println("[付款结果] " + payment);

        check(!sales.getFlowNo().equals(purchase.getFlowNo())
                        && !payment.getFlowNo().equals(sales.getFlowNo()),
                "三张单据审批流水号应各不相同");
        check(sales.getCostMs() >= 0 && purchase.getCostMs() >= 0
                        && payment.getCostMs() >= 0,
                "结果应记录耗时");

        // 模板方法必须 final
        Method auditMethod = AbstractAuditFlow.class.getMethod("audit", Document.class);
        check(Modifier.isFinal(auditMethod.getModifiers()), "audit 必须是 final");
        System.out.println("[PASS] 三种单据均产出审批流水号，audit 为 final");

        // 钩子验证：needNotify=false 时 afterAudit 不执行，beforeAudit 仍执行
        HookProbeFlow hookFlow = new HookProbeFlow();
        AuditResult hookResult = hookFlow.audit(
                new Document("PAY-HOOK", "PAYMENT", new BigDecimal("100.00"), 1));
        check(hookResult.isSuccess(), "钩子测试审核应成功");
        check(hookFlow.beforeCalled, "beforeAudit 钩子应被调用");
        check(!hookFlow.afterCalled, "needNotify=false 时 afterAudit 不应被调用");
        System.out.println("[PASS] beforeAudit/needNotify/afterAudit 钩子按预期生效");

        // 默认 beforeAudit 不覆盖也不影响流程（上面销售/付款均未覆盖且成功）
        check(new SalesOrderAuditFlow().audit(
                        new Document("SO-DEFAULT", "SALES", new BigDecimal("10.00"), 1))
                .isSuccess(), "默认 beforeAudit 钩子不应影响流程");
        System.out.println("[PASS] 22-2 单据审核流程模板全部验收项通过");
    }

    private static final class HookProbeFlow extends PaymentAuditFlow {
        private boolean beforeCalled;
        private boolean afterCalled;

        protected void beforeAudit(Document doc) {
            beforeCalled = true;
        }

        protected boolean needNotify() {
            return false;
        }

        protected void afterAudit(Document doc) {
            afterCalled = true;
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
