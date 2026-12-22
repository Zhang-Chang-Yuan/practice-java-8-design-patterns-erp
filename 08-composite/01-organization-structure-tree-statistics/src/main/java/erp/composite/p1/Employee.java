package erp.composite.p1;

import java.math.BigDecimal;

/**
 * 员工（叶子）
 */
public class Employee extends OrgUnit {
    private final String name;
    private final String position;
    private final BigDecimal salary;

    public Employee(String name, String position, BigDecimal salary) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int headcount() {
        // TODO: 返回 1
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal monthlyBudget() {
        // TODO: 返回月薪
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void print(String indent) {
        // TODO: 打印 姓名(岗位)
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
