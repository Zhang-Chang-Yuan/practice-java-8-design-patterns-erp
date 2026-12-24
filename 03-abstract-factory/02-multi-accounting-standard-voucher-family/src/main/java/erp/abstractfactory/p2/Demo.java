package erp.abstractfactory.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 多会计准则凭证族验收演示。 */
public class Demo {
    public static void main(String[] args) {
        List<Map<String, Object>> transactions = buildTransactions();

        AccountingService casService = new AccountingService(new CasAccountingFactory());
        AccountingService ifrsService = new AccountingService(new IfrsAccountingFactory());
        String casReport = casService.closeMonth(transactions);
        String ifrsReport = ifrsService.closeMonth(transactions);

        System.out.println("=== " + casService.standard() + " ===");
        System.out.println(casReport);
        System.out.println("=== " + ifrsService.standard() + " ===");
        System.out.println(ifrsReport);

        check(casReport.contains("1001") && casReport.contains("库存现金"),
                "CAS 报表应包含 1001 库存现金");
        check(casReport.contains("2202") && casReport.contains("应付账款"),
                "CAS 报表应包含 2202 应付账款");
        check(ifrsReport.contains("1000") && ifrsReport.contains("Cash"),
                "IFRS 报表应包含 1000 Cash");
        check(ifrsReport.contains("2000") && ifrsReport.contains("TradePayable"),
                "IFRS 报表应包含 2000 TradePayable");
        check(!ifrsReport.contains("库存现金"), "IFRS 报表不应出现 CAS 科目名称");
        check(!casReport.equals(ifrsReport), "两套准则输出应完全不同");

        testVoucherRender();
        testUnbalancedVoucher();
        testUnknownAccount();
        System.out.println("[PASS] 03-2 多会计准则凭证族全部验收项通过");
    }

    private static List<Map<String, Object>> buildTransactions() {
        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
        list.add(tx("V202612-001", "CASH", new BigDecimal("5000.00"), BigDecimal.ZERO));
        list.add(tx("V202612-001", "REVENUE", BigDecimal.ZERO, new BigDecimal("5000.00")));
        list.add(tx("V202612-002", "AP", new BigDecimal("1200.50"), BigDecimal.ZERO));
        list.add(tx("V202612-002", "CASH", BigDecimal.ZERO, new BigDecimal("1200.50")));
        return list;
    }

    private static Map<String, Object> tx(String voucherNo, String account,
                                          BigDecimal debit, BigDecimal credit) {
        Map<String, Object> map = new LinkedHashMap<String, Object>();
        map.put("voucherNo", voucherNo);
        map.put("account", account);
        map.put("debit", debit);
        map.put("credit", credit);
        return map;
    }

    private static void testVoucherRender() {
        Voucher cas = new CasAccountingFactory().createVoucher("V-RENDER-001");
        cas.addEntry("CASH", new BigDecimal("100.00"), BigDecimal.ZERO);
        cas.addEntry("REVENUE", BigDecimal.ZERO, new BigDecimal("100.00"));
        String casText = cas.render();

        Voucher ifrs = new IfrsAccountingFactory().createVoucher("V-RENDER-001");
        ifrs.addEntry("CASH", new BigDecimal("100.00"), BigDecimal.ZERO);
        ifrs.addEntry("REVENUE", BigDecimal.ZERO, new BigDecimal("100.00"));
        String ifrsText = ifrs.render();

        System.out.println(casText);
        System.out.println(ifrsText);
        check(cas.isBalanced() && ifrs.isBalanced(), "构造的两张凭证都应平衡");
        check(casText.contains("1001 库存现金") && ifrsText.contains("1000 Cash"),
                "凭证渲染应体现各自准则科目");
        check(!casText.equals(ifrsText), "同一业务凭证在两套准则下渲染应不同");
    }

    private static void testUnbalancedVoucher() {
        List<Map<String, Object>> bad = new ArrayList<Map<String, Object>>();
        bad.add(tx("BAD-001", "CASH", new BigDecimal("1000.00"), BigDecimal.ZERO));
        bad.add(tx("BAD-001", "REVENUE", BigDecimal.ZERO, new BigDecimal("900.00")));
        try {
            new AccountingService(new CasAccountingFactory()).closeMonth(bad);
            throw new AssertionError("借贷不平衡应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("BAD-001"), "异常消息应包含凭证号");
            check(expected.getMessage().contains("100"), "异常消息应包含差额");
            System.out.println("[PASS] 借贷不平衡异常: " + expected.getMessage());
        }
    }

    private static void testUnknownAccount() {
        List<Map<String, Object>> bad = new ArrayList<Map<String, Object>>();
        bad.add(tx("V-BAD-ACC", "NO_SUCH", new BigDecimal("10.00"), BigDecimal.ZERO));
        try {
            new AccountingService(new IfrsAccountingFactory()).closeMonth(bad);
            throw new AssertionError("未知科目应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("NO_SUCH"), "异常消息应包含非法科目");
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
