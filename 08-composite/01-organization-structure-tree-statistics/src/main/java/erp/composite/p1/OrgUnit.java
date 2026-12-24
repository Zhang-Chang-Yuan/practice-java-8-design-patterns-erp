package erp.composite.p1;

import java.math.BigDecimal;

/** 组织单元（叶子与容器的统一接口）。 */
public abstract class OrgUnit {
    public abstract String name();

    public abstract int headcount();

    public abstract BigDecimal monthlyBudget();

    public abstract void print(String indent);

    /** 默认不支持 add，叶子直接继承即可。 */
    public void add(OrgUnit unit) {
        throw new UnsupportedOperationException("叶子节点不支持 add: " + name());
    }

    public void remove(OrgUnit unit) {
        throw new UnsupportedOperationException("叶子节点不支持 remove: " + name());
    }
}
