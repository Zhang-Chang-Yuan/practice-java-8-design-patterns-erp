package erp.adapter.p3;

import java.math.BigDecimal;

/** 税控盘适配：对象适配器 vs 类适配器验收演示。 */
public class Demo {
    public static void main(String[] args) {
        InvoiceData data = new InvoiceData("INV20261221001", new BigDecimal("100.25"),
                "华东\"机械\"", "M001,M002");
        String json = data.toJson();
        check(json.contains("\"buyer\":\"华东\\\"机械\\\"\""),
                "toJson 应转义买家名中的双引号: " + json);
        System.out.println("JSON: " + json);

        InvoiceDevice objectAdapter = new TaxSdkAdapter();
        InvoiceDevice classAdapter = new TaxSdkClassAdapter();
        check(classAdapter instanceof TaxSdk, "类适配器应通过继承 TaxSdk 获得被适配者能力");

        String objectInvoiceNo = objectAdapter.print(data);
        String classInvoiceNo = classAdapter.print(data);
        check(objectInvoiceNo.equals(classInvoiceNo), "两种适配器应返回同一个发票号");
        check(objectAdapter.remain() == 100 && classAdapter.remain() == 100,
                "两种适配器 remain() 应一致");

        objectAdapter.cancel(objectInvoiceNo, "开票有误");
        classAdapter.cancel(classInvoiceNo, "开票有误");
        try {
            objectAdapter.cancel(objectInvoiceNo, "");
            throw new AssertionError("空作废原因应被拦截");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("作废失败"), "应抛作废失败业务异常");
        }
        try {
            classAdapter.cancel(classInvoiceNo, " ");
            throw new AssertionError("空白作废原因应被拦截");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("作废失败"), "类适配器也应抛业务异常");
        }

        OldSystemAdapter oldAdapter = new OldSystemAdapter(new TaxSdkAdapter());
        LegacyPrinter legacyPrinter = oldAdapter;
        legacyPrinter.printInvoice("INV-REV-001", 100.25);
        check("INV-REV-001".equals(oldAdapter.getLastPrintedInvoiceNo()),
                "老系统通过反向适配器应成功开票");
        try {
            oldAdapter.printInvoice("INV-NEG", -1.0);
            throw new AssertionError("负金额应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }

        System.out.println("[PASS] 06-3 税控盘对象适配器/类适配器与反向适配全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
