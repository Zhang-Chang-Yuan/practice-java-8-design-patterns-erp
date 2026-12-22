package erp.composite.p1;

import java.util.*;
import java.math.BigDecimal;

/**
 * 部门（容器）
 */
public class Department extends OrgUnit {
    private final String name;
    private final List<OrgUnit> children = new ArrayList<OrgUnit>();

    public Department(String name) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int headcount() {
        // TODO: 递归求和
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal monthlyBudget() {
        // TODO: 递归求和
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void print(String indent) {
        // TODO: 打印部门名 + 预算，再递归 children
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void add(OrgUnit unit) {
        // TODO: 拒绝 null 与重复
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public OrgUnit find(String target) {
        // TODO: 递归查找
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
