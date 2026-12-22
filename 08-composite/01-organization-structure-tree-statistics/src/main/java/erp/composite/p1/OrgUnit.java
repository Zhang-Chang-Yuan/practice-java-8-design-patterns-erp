package erp.composite.p1;

import java.math.BigDecimal;

/**
 * 组织单元（叶子与容器的统一接口）
 */
public abstract class OrgUnit {
    /** TODO: 名称 */
    public abstract String name();

    /** TODO: 人数 */
    public abstract int headcount();

    /** TODO: 月度预算 */
    public abstract BigDecimal monthlyBudget();

    /** TODO: 缩进打印 */
    public abstract void print(String indent);

    public void add(OrgUnit unit) {
        // TODO: 默认实现抛 UnsupportedOperationException（叶子不该有 add）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void remove(OrgUnit unit) {
        // TODO: 同上
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
