package erp.composite.p1;

import java.math.BigDecimal;

/** 组织架构树统计验收演示。 */
public class Demo {
    public static void main(String[] args) {
        Department group = new Department("集团");
        Department manufacturing = new Department("制造事业部");
        Department plant1 = new Department("一厂");
        Department assembly = new Department("装配车间");
        Department finance = new Department("财务中心");
        Department hr = new Department("人力中心");

        assembly.add(new Employee("员工1", "装配工", new BigDecimal("5000")));
        assembly.add(new Employee("员工2", "装配工", new BigDecimal("6000")));
        plant1.add(assembly);
        plant1.add(new Employee("员工3", "质检员", new BigDecimal("7000")));
        manufacturing.add(plant1);
        manufacturing.add(new Employee("员工4", "计划员", new BigDecimal("8000")));
        finance.add(new Employee("员工5", "会计", new BigDecimal("9000")));
        finance.add(new Employee("员工6", "出纳", new BigDecimal("10000")));
        hr.add(new Employee("员工7", "招聘专员", new BigDecimal("11000")));
        hr.add(new Employee("员工8", "薪酬专员", new BigDecimal("12000")));

        group.add(manufacturing);
        group.add(finance);
        group.add(hr);

        group.print("");
        check(group.headcount() == 8, "根节点人数应为 8，实际=" + group.headcount());
        check(group.monthlyBudget().compareTo(new BigDecimal("68000")) == 0,
                "根节点月预算应为 68000，实际=" + group.monthlyBudget());

        OrgUnit found = group.find("装配车间");
        check(found instanceof Department && "装配车间".equals(found.name()),
                "find 应能找到第 4 层班组 装配车间");
        check(group.find("不存在的部门") == null, "找不到应返回 null");
        check(new BigDecimal("68000").compareTo(group.monthlyBudget()) == 0,
                "预算应为所有员工月薪之和");
        String path = group.pathOf("装配车间");
        check("集团/制造事业部/一厂/装配车间".equals(path), "pathOf 路径不正确: " + path);
        System.out.println("[INFO] 装配车间路径: " + path);

        Employee leaf = new Employee("测试员工", "测试岗位", BigDecimal.ONE);
        try {
            leaf.add(new Employee("子员工", "岗位", BigDecimal.ONE));
            throw new AssertionError("Employee.add 应抛 UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        try {
            group.add(manufacturing);
            throw new AssertionError("重复 add 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("重复"), "重复添加异常信息不明确");
        }
        try {
            group.add(null);
            throw new AssertionError("add(null) 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 08-1 组织架构树统计全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
