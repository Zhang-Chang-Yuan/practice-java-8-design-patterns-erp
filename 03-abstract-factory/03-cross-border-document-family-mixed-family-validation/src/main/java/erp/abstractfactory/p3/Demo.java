package erp.abstractfactory.p3;

import java.math.BigDecimal;
import java.util.Arrays;

/** 跨境单据族与串族校验验收演示。 */
public class Demo {
    public static void main(String[] args) {
        DocumentFactory cnFactory = new CnDocumentFactory();
        System.out.println("CN 族产品: " + productClasses(cnFactory));
        check("CN".equals(cnFactory.createInvoice().country())
                && "CN".equals(cnFactory.createPackingList().country())
                && "CN".equals(cnFactory.createCustomsForm().country()),
                "CN 工厂创建的三份单据都应为 CN");

        DocumentBundle cnBundle = new DocumentBundle(cnFactory);
        String cnRendered = cnBundle.render(orderFor("CN", "张三"));
        System.out.println("--- CN 正常单据 ---\n" + cnRendered);
        check(cnRendered.contains("[CN-INVOICE]")
                && cnRendered.contains("[CN-PACKING-LIST]")
                && cnRendered.contains("[CN-CUSTOMS-FORM]"), "三份 CN 单据都应带国家前缀");

        DocumentBundle euBundle = new DocumentBundle(new EuDocumentFactory());
        String euRendered = euBundle.render(orderFor("EU", "Hans"));
        System.out.println("--- EU 正常单据 ---\n" + euRendered);
        check(euRendered.contains("[EU-INVOICE]")
                && euRendered.contains("[EU-PACKING-LIST]")
                && euRendered.contains("[EU-CUSTOMS-FORM]"), "EU 族应可正常生成三份单据");

        cnBundle.replaceInvoice(new UsInvoice());
        try {
            cnBundle.render(orderFor("CN", "张三"));
            throw new AssertionError("串族后 render 应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("US") && expected.getMessage().contains("CN"),
                    "串族异常消息应包含 CN/US: " + expected.getMessage());
            System.out.println("[PASS] 串族事故被拦截: " + expected.getMessage());
        }

        try {
            new DocumentBundle(null);
            throw new AssertionError("null 工厂应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 03-3 跨境单据族与串族校验全部验收项通过");
    }

    private static OrderInfo orderFor(String country, String consignee) {
        return new OrderInfo("SO20261221001", consignee, country, new BigDecimal("5000.00"),
                "USD", Arrays.asList("M001", "M002"));
    }

    private static String productClasses(DocumentFactory factory) {
        return factory.createInvoice().getClass().getSimpleName() + ", "
                + factory.createPackingList().getClass().getSimpleName() + ", "
                + factory.createCustomsForm().getClass().getSimpleName();
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
