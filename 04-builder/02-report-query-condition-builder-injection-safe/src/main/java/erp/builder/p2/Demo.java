package erp.builder.p2;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** 报表查询条件构建器验收演示。 */
public class Demo {
    public static void main(String[] args) {
        testComplexQuery();
        testInjectionOnlyInParams();
        testEmptyInAndDefaultOrder();
        testNullEq();
        testRejectDangerousIdentifiers();
        System.out.println("[PASS] 04-2 报表查询条件构建器全部验收项通过");
    }

    private static void testComplexQuery() {
        Query query = new QueryBuilder("po_order")
                .select("id, supplier")
                .eq("supplier", "华东机械")
                .ge("amount", new BigDecimal("1000.00"))
                .le("amount", new BigDecimal("5000.00"))
                .between("biz_date", "2026-12-01", "2026-12-31")
                .in("status", Arrays.asList("OPEN", "APPROVED"))
                .like("remark", "紧急")
                .limit(20)
                .build();
        System.out.println(query);
        check(countChar(query.getSql(), '?') == query.getParams().size(),
                "SQL 中 ? 数量必须等于 params.size()");
        check(query.getParams().size() == 8, "示例应产生 8 个参数");
        check(query.getSql().contains(" status in (?, ?)"), "in 应生成两个占位符");
        check(query.getSql().contains(" between ? and ?"), "between 应生成两个占位符");
        check(query.getSql().contains("remark like ?"), "like 的 % 不应拼进 SQL");
        check(query.getParams().get(7).equals("%紧急%"), "like 参数应包含通配符");
        check(query.getSql().contains(" order by id desc limit 20"),
                "未设置 orderBy 应默认 id desc 且 limit 在最后");
        try {
            query.getParams().add("HACK");
            throw new AssertionError("params 应为只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        System.out.println("[PASS] 多条件 SQL、占位符数量与默认排序");
    }

    private static void testInjectionOnlyInParams() {
        String attack = "' OR 1=1 --";
        Query query = new QueryBuilder("po_order").eq("supplier", attack).build();
        check(!query.getSql().contains("'"), "SQL 中不应出现单引号");
        check(!query.getSql().contains("OR 1=1"), "攻击串不能进入 SQL");
        check(query.getParams().size() == 1 && attack.equals(query.getParams().get(0)),
                "攻击串应只出现在 params");
        System.out.println("[PASS] 注入串只进入 params: " + query);
    }

    private static void testEmptyInAndDefaultOrder() {
        Query emptyIn = new QueryBuilder("po_order")
                .in("status", Collections.<String>emptyList())
                .build();
        check(!emptyIn.getSql().contains("in ()"), "空集合不能生成 in ()");
        check(emptyIn.getParams().isEmpty(), "空集合不应产生参数");
        check(emptyIn.getSql().contains("order by id desc"), "默认排序应为 id desc");

        Query ordered = new QueryBuilder("po_order")
                .orderBy("created_at", false)
                .limit(10)
                .build();
        check(ordered.getSql().contains("order by created_at desc limit 10"),
                "显式 orderBy 与 limit 顺序应正确");
        System.out.println("[PASS] in 空集合忽略、默认排序与显式排序");
    }

    private static void testNullEq() {
        Query query = new QueryBuilder("po_order").eq("deleted_at", null).build();
        check(query.getSql().contains("deleted_at is null"), "eq null 应生成 is null");
        check(query.getParams().isEmpty(), "is null 不应产生参数");
        System.out.println("[PASS] eq null 生成 is null");
    }

    private static void testRejectDangerousIdentifiers() {
        expectIllegal(new Runnable() {
            public void run() { new QueryBuilder("po_order; drop table"); }
        }, "危险表名");
        expectIllegal(new Runnable() {
            public void run() { new QueryBuilder("po_order").eq("status; --", "x"); }
        }, "危险列名");
        expectIllegal(new Runnable() {
            public void run() { new QueryBuilder("po_order").select("id from dual"); }
        }, "危险 select 列");
        expectIllegal(new Runnable() {
            public void run() { new QueryBuilder("po_order").limit(-1); }
        }, "负 limit");
        System.out.println("[PASS] 危险表名/列名与非法 limit 均被拒绝");
    }

    private static void expectIllegal(Runnable action, String label) {
        try {
            action.run();
            throw new AssertionError(label + " 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
    }

    private static int countChar(String text, char target) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
