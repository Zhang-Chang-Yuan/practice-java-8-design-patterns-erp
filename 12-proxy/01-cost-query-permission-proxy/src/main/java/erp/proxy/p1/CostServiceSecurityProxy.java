package erp.proxy.p1;

import java.math.BigDecimal;

/**
 * 安全代理（静态代理）
 */
public class CostServiceSecurityProxy implements CostService {
    private final CostService target;
    private final UserContext user;

    public CostServiceSecurityProxy(CostService target, UserContext user) {
        // TODO: 拒绝 null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal queryCost(String item) {
        // TODO: 校验 COST_ACCOUNTANT 角色，再转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal queryMargin(String item) {
        // TODO: 校验 marginApproved，再转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
