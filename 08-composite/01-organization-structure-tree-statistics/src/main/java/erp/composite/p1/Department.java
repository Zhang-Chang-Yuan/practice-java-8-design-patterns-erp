package erp.composite.p1;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 部门（容器）。 */
public class Department extends OrgUnit {
    private final String name;
    private final List<OrgUnit> children = new ArrayList<OrgUnit>();

    public Department(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("部门名不能为空");
        }
        this.name = name.trim();
    }

    public String name() {
        return name;
    }

    public int headcount() {
        int total = 0;
        for (OrgUnit child : children) {
            total += child.headcount();
        }
        return total;
    }

    public BigDecimal monthlyBudget() {
        BigDecimal total = BigDecimal.ZERO;
        for (OrgUnit child : children) {
            total = total.add(child.monthlyBudget());
        }
        return total;
    }

    public void print(String indent) {
        String prefix = indent == null ? "" : indent;
        System.out.println(prefix + "[部门] " + name + " 人数=" + headcount()
                + " 预算=" + monthlyBudget().toPlainString());
        for (OrgUnit child : children) {
            child.print(prefix + "  ");
        }
    }

    public void add(OrgUnit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("组织单元不能为空");
        }
        if (unit == this) {
            throw new IllegalArgumentException("部门不能把自己添加为自己的子节点");
        }
        if (children.contains(unit)) {
            throw new IllegalArgumentException("不能重复添加组织单元: " + unit.name());
        }
        children.add(unit);
    }

    public void remove(OrgUnit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("组织单元不能为空");
        }
        children.remove(unit);
    }

    public List<OrgUnit> getChildren() {
        return Collections.unmodifiableList(children);
    }

    /** 递归查找组织单元，找不到返回 null。 */
    public OrgUnit find(String target) {
        if (target == null || target.trim().isEmpty()) {
            return null;
        }
        String key = target.trim();
        if (name.equals(key)) {
            return this;
        }
        for (OrgUnit child : children) {
            if (key.equals(child.name())) {
                return child;
            }
            if (child instanceof Department) {
                OrgUnit found = ((Department) child).find(key);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    /** 加分项：返回从当前节点到目标节点的路径，找不到返回 null。 */
    public String pathOf(String target) {
        if (target == null || target.trim().isEmpty()) {
            return null;
        }
        String key = target.trim();
        if (name.equals(key)) {
            return name;
        }
        for (OrgUnit child : children) {
            if (key.equals(child.name())) {
                return name + "/" + child.name();
            }
            if (child instanceof Department) {
                String sub = ((Department) child).pathOf(key);
                if (sub != null) {
                    return name + "/" + sub;
                }
            }
        }
        return null;
    }
}
