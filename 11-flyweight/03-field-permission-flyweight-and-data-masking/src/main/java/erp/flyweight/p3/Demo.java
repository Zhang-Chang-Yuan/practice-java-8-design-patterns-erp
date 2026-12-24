package erp.flyweight.p3;

import java.util.LinkedHashMap;
import java.util.Map;

/** 字段权限享元与数据脱敏验收演示。 */
public class Demo {
    public static void main(String[] args) {
        PermissionFactory factory = new PermissionFactory();
        DataMasker masker = new DataMasker();
        UserContext sales = new UserContext("u001", "SALES", "销售部");
        UserContext finance = new UserContext("u002", "FINANCE", "财务部");

        Map<String, String> row = new LinkedHashMap<String, String>();
        row.put("amount", "12345.678");
        row.put("phone", "13812348888");
        row.put("cost", "8000.00");
        row.put("customer", "华东机械");
        row.put("salesman", "张三");
        Map<String, String> original = new LinkedHashMap<String, String>(row);
        String before = row.toString();

        // 1000 行 x 5 字段交替角色，验证工厂只加载一次配置且缓存大小不随行数增长
        for (int i = 0; i < 1000; i++) {
            UserContext user = (i % 2 == 0) ? sales : finance;
            Map<String, String> masked = masker.maskRow(row, user, factory);
            check(masked.size() == 5, "maskRow 应返回 5 个字段");
        }
        check(factory.loadCountForTest() == 1, "1000 行 x 5 字段只应加载一次 CSV");
        check(factory.size() == 10, "工厂缓存应等于 CSV 配置条数 10，实际=" + factory.size());
        check(row.equals(original) && before.equals(row.toString()),
                "maskRow 不得修改入参 Map");

        Map<String, String> salesMasked = masker.maskRow(row, sales, factory);
        check("12345.68".equals(salesMasked.get("amount")), "SALES amount 应保留 2 位: "
                + salesMasked.get("amount"));
        check("138****8888".equals(salesMasked.get("phone")), "SALES phone 应脱敏");
        check("***".equals(salesMasked.get("cost")), "SALES cost 应为 ***");
        check("华东机械".equals(salesMasked.get("customer")), "SALES customer 可见");

        Map<String, String> financeMasked = masker.maskRow(row, finance, factory);
        check("12345.678".equals(financeMasked.get("amount")), "FINANCE amount 应原样可见");
        check("8000.00".equals(financeMasked.get("cost")), "FINANCE cost 应原样可见");
        check("138****8888".equals(financeMasked.get("phone")), "FINANCE phone 仍应脱敏");

        // 未配置字段默认 VISIBLE，且默认享元不进入缓存
        FieldPermission defaultPerm = factory.get("SALES", "unknown_field");
        check(FieldPermission.VISIBLE.equals(defaultPerm.getMaskType()), "未配置字段默认 VISIBLE");
        check(factory.size() == 10, "默认享元不应写入业务缓存");
        check("原文".equals(masker.mask("原文", defaultPerm)), "默认 VISIBLE 应返回原值");

        testRulesAndExceptions(masker);
        System.out.println("SALES 脱敏结果: " + salesMasked);
        System.out.println("FINANCE 脱敏结果: " + financeMasked);
        System.out.println("[PASS] 11-3 字段权限享元与数据脱敏全部验收项通过");
    }

    private static void testRulesAndExceptions(DataMasker masker) {
        check("张*".equals(masker.mask("张三",
                new FieldPermission("name", FieldPermission.MASK, "name"))), "name 规则");
        check("440101********1234".equals(masker.mask("440101199001011234",
                        new FieldPermission("id", FieldPermission.MASK, "idCard"))),
                "idCard 规则");
        check(masker.mask(null,
                new FieldPermission("phone", FieldPermission.MASK, "phone")) == null,
                "null 值应返回 null");
        try {
            new FieldPermission("x", "BAD_TYPE", "");
            throw new AssertionError("非法 maskType 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            masker.mask("abc",
                    new FieldPermission("amount", FieldPermission.MASK, "money"));
            throw new AssertionError("非法金额应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            masker.mask("x", null);
            throw new AssertionError("null 权限应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] phone/money/name/idCard 规则与异常分支");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
