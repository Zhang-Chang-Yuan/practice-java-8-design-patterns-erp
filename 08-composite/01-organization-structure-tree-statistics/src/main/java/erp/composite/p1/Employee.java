package erp.composite.p1;

import java.math.BigDecimal;

/** 员工（叶子）。 */
public class Employee extends OrgUnit {
    private final String name;
    private final String position;
    private final BigDecimal salary;

    public Employee(String name, String position, BigDecimal salary) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("position 不能为空");
        }
        if (salary == null || salary.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("salary 不能为空且不能为负数");
        }
        this.name = name.trim();
        this.position = position.trim();
        this.salary = salary;
    }

    public String name() {
        return name;
    }

    public int headcount() {
        return 1;
    }

    public BigDecimal monthlyBudget() {
        return salary;
    }

    public void print(String indent) {
        String prefix = indent == null ? "" : indent;
        System.out.println(prefix + name + "(" + position + ") 月薪="
                + salary.toPlainString());
    }
}
