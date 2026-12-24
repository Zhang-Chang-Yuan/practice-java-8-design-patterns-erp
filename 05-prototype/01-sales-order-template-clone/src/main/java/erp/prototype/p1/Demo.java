package erp.prototype.p1;

import java.math.BigDecimal;
import java.time.LocalDate;

/** 销售订单模板克隆验收演示。 */
public class Demo {
    public static void main(String[] args) {
        OrderTemplate template = new OrderTemplate();
        template.setName("标准华东订单");
        template.setCustomer("华东机械");
        template.setAddress("广州市天河区体育西路 1 号");
        template.setPayTerm("NET30");
        template.setOrderNo("TPL-001");
        template.setOrderDate(LocalDate.of(2026, 12, 1));
        template.addLine(new OrderLine("M001", new BigDecimal("2"), new BigDecimal("100.00")));
        template.addLine(new OrderLine("M002", new BigDecimal("5"), new BigDecimal("20.00")));

        TemplateRegistry registry = new TemplateRegistry();
        registry.register("标准华东订单", template);

        OrderTemplate south = template.clone();
        south.setName("标准华南订单");
        south.setCustomer("华南电子");
        registry.register("标准华南订单", south);
        OrderTemplate double11 = template.clone();
        double11.setName("双11模板");
        registry.register("双11模板", double11);
        check(registry.names().toString().equals("[标准华东订单, 标准华南订单, 双11模板]"),
                "names() 应保持注册顺序");

        OrderTemplate first = registry.createFrom("标准华东订单");
        OrderTemplate second = registry.createFrom("标准华东订单");
        check(first != second, "两次创建应得到不同对象");
        check(first.getLines() != template.getLines(), "克隆体 List 不应与模板共享");
        check(first.getLines().get(0) != template.getLines().get(0),
                "克隆体明细行不应与模板共享");
        check(first.getOrderNo() == null && "DRAFT".equals(first.getStatus()),
                "克隆体应重置 orderNo/status");
        check("TPL-001".equals(template.getOrderNo()), "模板自身 orderNo 不应被重置");

        second.getLines().get(0).setQty(new BigDecimal("99"));
        check(new BigDecimal("2").compareTo(template.getLines().get(0).getQty()) == 0,
                "改第二单不应影响模板");
        check(new BigDecimal("2").compareTo(first.getLines().get(0).getQty()) == 0,
                "改第二单不应影响第一单");

        try {
            first.getLines().add(new OrderLine("HACK", BigDecimal.ONE, BigDecimal.ONE));
            throw new AssertionError("getLines() 应返回只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        try {
            registry.createFrom("不存在模板");
            throw new AssertionError("不存在模板应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("不存在模板")
                    && expected.getMessage().contains("标准华东订单"),
                    "异常消息应包含请求 key 与候选模板");
        }

        System.out.println("--- 原模板 ---\n" + template);
        System.out.println("--- 克隆单 1 ---\n" + first);
        System.out.println("--- 克隆单 2（已改第一行数量为 99）---\n" + second);
        System.out.println("[PASS] 05-1 销售订单模板克隆全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
